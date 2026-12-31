package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

enum class SoundEvent {
    TAP,
    BUZZER,
    STEAL_ALERT,
    CORRECT,
    WRONG,
    TICK,
    VICTORY
}

/**
 * 100% offline procedural PCM sound engine with pre-baked harmonic waveforms.
 * Produces distinct, pleasant game sounds without external audio files or internet.
 */
class SoundEffectsEngine(private val context: Context) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val sampleRate = 22050
    private val cache = ConcurrentHashMap<SoundEvent, ShortArray>()

    init {
        scope.launch {
            SoundEvent.entries.forEach { event ->
                cache[event] = synthesize(event)
            }
        }
    }

    private fun vibrator(): Vibrator? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vm?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    }

    fun play(event: SoundEvent, soundEnabled: Boolean, vibrationEnabled: Boolean) {
        if (vibrationEnabled) {
            triggerHaptic(event)
        }
        if (soundEnabled) {
            scope.launch {
                playPcm(cache.getOrPut(event) { synthesize(event) })
            }
        }
    }

    private fun triggerHaptic(event: SoundEvent) {
        try {
            val v = vibrator() ?: return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val effect = when (event) {
                    SoundEvent.TAP -> VibrationEffect.createOneShot(18L, 90)
                    SoundEvent.BUZZER -> VibrationEffect.createOneShot(60L, 220)
                    SoundEvent.STEAL_ALERT -> VibrationEffect.createWaveform(longArrayOf(0, 45, 55, 65), -1)
                    SoundEvent.CORRECT -> VibrationEffect.createWaveform(longArrayOf(0, 30, 35, 50), -1)
                    SoundEvent.WRONG -> VibrationEffect.createOneShot(150L, 210)
                    SoundEvent.TICK -> VibrationEffect.createOneShot(12L, 60)
                    SoundEvent.VICTORY -> VibrationEffect.createWaveform(longArrayOf(0, 45, 50, 45, 50, 90), -1)
                }
                v.vibrate(effect)
            } else {
                @Suppress("DEPRECATION")
                val ms = when (event) {
                    SoundEvent.TAP, SoundEvent.TICK -> 15L
                    SoundEvent.BUZZER -> 60L
                    SoundEvent.WRONG -> 140L
                    else -> 80L
                }
                v.vibrate(ms)
            }
        } catch (_: Exception) {
        }
    }

    private fun playPcm(samples: ShortArray) {
        var track: AudioTrack? = null
        try {
            val byteSize = samples.size * 2
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            val format = AudioFormat.Builder()
                .setSampleRate(sampleRate)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()

            track = AudioTrack.Builder()
                .setAudioAttributes(attrs)
                .setAudioFormat(format)
                .setBufferSizeInBytes(byteSize.coerceAtLeast(2048))
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(samples, 0, samples.size)
            track.play()
            val durationMs = (samples.size * 1000L) / sampleRate + 60L
            Thread.sleep(durationMs)
        } catch (_: Exception) {
        } finally {
            try {
                track?.stop()
                track?.release()
            } catch (_: Exception) {
            }
        }
    }

    private fun synthesize(event: SoundEvent): ShortArray {
        return when (event) {
            // Soft crisp click for UI buttons
            SoundEvent.TAP -> toneSequence(
                listOf(Note(680.0, 0.045, 0.35, decay = 28.0))
            )
            // Energetic bell chime for winning the buzzer
            SoundEvent.BUZZER -> mix(
                toneSequence(listOf(Note(523.25, 0.08, 0.55, decay = 9.0), Note(783.99, 0.24, 0.65, decay = 6.5))),
                toneSequence(listOf(Note(1046.5, 0.28, 0.25, decay = 10.0)))
            )
            // Urgent dual alert pulse for 5-second steal opportunity
            SoundEvent.STEAL_ALERT -> toneSequence(
                listOf(
                    Note(880.0, 0.09, 0.55, decay = 10.0),
                    Note(0.0, 0.05, 0.0),
                    Note(987.77, 0.14, 0.6, decay = 8.0)
                )
            )
            // Bright ascending major arpeggio for correct answer
            SoundEvent.CORRECT -> toneSequence(
                listOf(
                    Note(523.25, 0.085, 0.48, decay = 10.0),
                    Note(659.25, 0.085, 0.52, decay = 10.0),
                    Note(783.99, 0.095, 0.58, decay = 9.0),
                    Note(1046.50, 0.24, 0.62, decay = 5.5)
                )
            )
            // Warm gentle descending buzz for wrong answer / -1 penalty
            SoundEvent.WRONG -> toneSequence(
                listOf(
                    Note(293.66, 0.16, 0.55, decay = 6.5, harmonic = 0.25),
                    Note(220.00, 0.28, 0.6, decay = 5.0, harmonic = 0.30)
                )
            )
            // Subtle countdown tick
            SoundEvent.TICK -> toneSequence(
                listOf(Note(980.0, 0.032, 0.22, decay = 35.0))
            )
            // Joyful victory fanfare
            SoundEvent.VICTORY -> toneSequence(
                listOf(
                    Note(523.25, 0.10, 0.5, decay = 8.0),
                    Note(659.25, 0.10, 0.52, decay = 8.0),
                    Note(783.99, 0.10, 0.56, decay = 8.0),
                    Note(1046.50, 0.14, 0.62, decay = 6.0),
                    Note(783.99, 0.09, 0.45, decay = 8.0),
                    Note(1046.50, 0.34, 0.68, decay = 4.2, harmonic = 0.2)
                )
            )
        }
    }

    private data class Note(
        val freqHz: Double,
        val durationSec: Double,
        val amplitude: Double,
        val decay: Double = 7.0,
        val harmonic: Double = 0.16
    )

    private fun toneSequence(notes: List<Note>): ShortArray {
        val totalSamples = notes.sumOf { (it.durationSec * sampleRate).toInt() }
        val out = ShortArray(totalSamples)
        var cursor = 0
        for (note in notes) {
            val count = (note.durationSec * sampleRate).toInt()
            if (note.freqHz > 0.0) {
                for (i in 0 until count) {
                    val t = i.toDouble() / sampleRate
                    val attack = (i / (0.006 * sampleRate)).coerceIn(0.0, 1.0)
                    val envelope = attack * exp(-note.decay * t)
                    val base = sin(2.0 * PI * note.freqHz * t)
                    val over = sin(4.0 * PI * note.freqHz * t) * note.harmonic
                    val value = (base + over) * envelope * note.amplitude
                    out[cursor + i] = (value.coerceIn(-1.0, 1.0) * Short.MAX_VALUE).toInt().toShort()
                }
            }
            cursor += count
        }
        return out
    }

    private fun mix(a: ShortArray, b: ShortArray): ShortArray {
        val size = maxOf(a.size, b.size)
        val out = ShortArray(size)
        for (i in 0 until size) {
            val va = if (i < a.size) a[i].toInt() else 0
            val vb = if (i < b.size) b[i].toInt() else 0
            out[i] = (va + vb).coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return out
    }

    fun release() {
        cache.clear()
    }
}
