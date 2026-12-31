package com.example.bluetooth

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.util.UUID

enum class BluetoothConnectionState {
    IDLE,
    HOSTING_WAITING,
    CONNECTING,
    CONNECTED,
    ERROR
}

data class DiscoveredDeviceItem(
    val name: String,
    val address: String,
    val device: BluetoothDevice,
    val isPaired: Boolean
)

class BluetoothDuelManager(private val context: Context) {

    companion object {
        private const val SERVICE_NAME = "QuranDuelRFCOMM"
        val SERVICE_UUID: UUID = UUID.fromString("a7d9b410-9c42-4f8a-b8b1-3d9201a7e114")
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val bluetoothManager: BluetoothManager? =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager
    private val adapter: BluetoothAdapter? = bluetoothManager?.adapter

    private val _connectionState = MutableStateFlow(BluetoothConnectionState.IDLE)
    val connectionState: StateFlow<BluetoothConnectionState> = _connectionState.asStateFlow()

    private val _statusMessage = MutableStateFlow("")
    val statusMessage: StateFlow<String> = _statusMessage.asStateFlow()

    private val _isHost = MutableStateFlow(false)
    val isHost: StateFlow<Boolean> = _isHost.asStateFlow()

    private val _remotePlayerName = MutableStateFlow("المنافس")
    val remotePlayerName: StateFlow<String> = _remotePlayerName.asStateFlow()

    private val _pairedDevices = MutableStateFlow<List<DiscoveredDeviceItem>>(emptyList())
    val pairedDevices: StateFlow<List<DiscoveredDeviceItem>> = _pairedDevices.asStateFlow()

    private val _discoveredDevices = MutableStateFlow<List<DiscoveredDeviceItem>>(emptyList())
    val discoveredDevices: StateFlow<List<DiscoveredDeviceItem>> = _discoveredDevices.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()

    private val _incomingPackets = MutableSharedFlow<DuelPacket>(extraBufferCapacity = 64)
    val incomingPackets: SharedFlow<DuelPacket> = _incomingPackets.asSharedFlow()

    private var serverSocket: BluetoothServerSocket? = null
    private var activeSocket: BluetoothSocket? = null
    private var writer: BufferedWriter? = null
    private var ioJob: Job? = null
    private var discoveryReceiverRegistered = false

    fun isBluetoothSupported(): Boolean = adapter != null

    fun isBluetoothEnabled(): Boolean = adapter?.isEnabled == true

    fun requiredPermissions(): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            arrayOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_ADVERTISE
            )
        } else {
            arrayOf(
                Manifest.permission.BLUETOOTH,
                Manifest.permission.BLUETOOTH_ADMIN,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        }
    }

    fun hasAllPermissions(): Boolean {
        return requiredPermissions().all { perm ->
            ContextCompat.checkSelfPermission(context, perm) == PackageManager.PERMISSION_GRANTED
        }
    }

    @SuppressLint("MissingPermission")
    fun refreshPairedDevices() {
        if (!hasAllPermissions() || adapter == null || !adapter.isEnabled) {
            _pairedDevices.value = emptyList()
            return
        }
        val list = adapter.bondedDevices.orEmpty().map { dev ->
            DiscoveredDeviceItem(
                name = dev.name ?: "جهاز غير معروف",
                address = dev.address,
                device = dev,
                isPaired = true
            )
        }.sortedBy { it.name }
        _pairedDevices.value = list
    }

    private val discoveryReceiver = object : BroadcastReceiver() {
        @SuppressLint("MissingPermission")
        override fun onReceive(ctx: Context?, intent: Intent?) {
            when (intent?.action) {
                BluetoothDevice.ACTION_FOUND -> {
                    val device: BluetoothDevice? =
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java)
                        } else {
                            @Suppress("DEPRECATION")
                            intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                        }
                    if (device != null && hasAllPermissions()) {
                        val item = DiscoveredDeviceItem(
                            name = device.name ?: "جهاز بلوتوث (${device.address.takeLast(5)})",
                            address = device.address,
                            device = device,
                            isPaired = device.bondState == BluetoothDevice.BOND_BONDED
                        )
                        val current = _discoveredDevices.value.toMutableList()
                        if (current.none { it.address == item.address }) {
                            current.add(item)
                            _discoveredDevices.value = current
                        }
                    }
                }
                BluetoothAdapter.ACTION_DISCOVERY_FINISHED -> {
                    _isScanning.value = false
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun startDiscovery() {
        if (!hasAllPermissions() || adapter == null || !adapter.isEnabled) return
        refreshPairedDevices()
        _discoveredDevices.value = emptyList()
        if (!discoveryReceiverRegistered) {
            val filter = IntentFilter().apply {
                addAction(BluetoothDevice.ACTION_FOUND)
                addAction(BluetoothAdapter.ACTION_DISCOVERY_FINISHED)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.registerReceiver(discoveryReceiver, filter, Context.RECEIVER_EXPORTED)
            } else {
                context.registerReceiver(discoveryReceiver, filter)
            }
            discoveryReceiverRegistered = true
        }
        if (adapter.isDiscovering) {
            adapter.cancelDiscovery()
        }
        _isScanning.value = adapter.startDiscovery()
    }

    @SuppressLint("MissingPermission")
    fun stopDiscovery() {
        if (hasAllPermissions() && adapter?.isDiscovering == true) {
            adapter.cancelDiscovery()
        }
        _isScanning.value = false
    }

    @SuppressLint("MissingPermission")
    fun startHosting(localPlayerName: String) {
        if (!hasAllPermissions() || adapter == null || !adapter.isEnabled) {
            _connectionState.value = BluetoothConnectionState.ERROR
            _statusMessage.value = "يرجى تفعيل البلوتوث ومنح الأذونات المطلوبة أولاً."
            return
        }
        disconnect(keepStatus = false)
        _isHost.value = true
        _connectionState.value = BluetoothConnectionState.HOSTING_WAITING
        _statusMessage.value = "بانتظار انضمام اللاعب الثاني عبر البلوتوث..."

        ioJob = scope.launch {
            try {
                val srv = adapter.listenUsingRfcommWithServiceRecord(SERVICE_NAME, SERVICE_UUID)
                serverSocket = srv
                val socket = srv.accept() // blocking until client connects or canceled
                srv.close()
                serverSocket = null
                onSocketConnected(socket, localPlayerName)
            } catch (e: IOException) {
                if (_connectionState.value == BluetoothConnectionState.HOSTING_WAITING) {
                    _connectionState.value = BluetoothConnectionState.ERROR
                    _statusMessage.value = "تعذّر استقبال الاتصال: ${e.localizedMessage ?: "انتهى الانتظار"}"
                }
            }
        }
    }

    @SuppressLint("MissingPermission")
    fun connectToDevice(device: BluetoothDevice, localPlayerName: String) {
        if (!hasAllPermissions() || adapter == null || !adapter.isEnabled) {
            _connectionState.value = BluetoothConnectionState.ERROR
            _statusMessage.value = "يرجى تفعيل البلوتوث ومنح الأذونات المطلوبة أولاً."
            return
        }
        stopDiscovery()
        disconnect(keepStatus = false)
        _isHost.value = false
        _connectionState.value = BluetoothConnectionState.CONNECTING
        _statusMessage.value = "جاري الاتصال بـ ${device.name ?: device.address}..."

        ioJob = scope.launch {
            try {
                val socket = device.createRfcommSocketToServiceRecord(SERVICE_UUID)
                adapter.cancelDiscovery()
                socket.connect()
                onSocketConnected(socket, localPlayerName)
            } catch (e: IOException) {
                _connectionState.value = BluetoothConnectionState.ERROR
                _statusMessage.value = "فشل الاتصال بالجهاز. تأكد أن المضيف فتح الغرفة أولاً."
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun onSocketConnected(socket: BluetoothSocket, localPlayerName: String) {
        activeSocket = socket
        val remoteLabel = if (hasAllPermissions()) {
            socket.remoteDevice?.name ?: "اللاعب المنافس"
        } else {
            "اللاعب المنافس"
        }
        _remotePlayerName.value = remoteLabel
        writer = BufferedWriter(OutputStreamWriter(socket.outputStream, Charsets.UTF_8))
        _connectionState.value = BluetoothConnectionState.CONNECTED
        _statusMessage.value = "متصل مع $remoteLabel"

        sendPacket(DuelPacket.Hello(localPlayerName))

        scope.launch {
            try {
                val reader = BufferedReader(InputStreamReader(socket.inputStream, Charsets.UTF_8))
                while (isActive) {
                    val line = reader.readLine() ?: break
                    val packet = BluetoothDuelProtocol.decode(line)
                    if (packet != null) {
                        if (packet is DuelPacket.Hello) {
                            _remotePlayerName.value = packet.playerName
                            _statusMessage.value = "متصل مع ${packet.playerName}"
                        }
                        _incomingPackets.emit(packet)
                    }
                }
            } catch (_: IOException) {
                // Socket closed
            } finally {
                if (_connectionState.value == BluetoothConnectionState.CONNECTED) {
                    _connectionState.value = BluetoothConnectionState.ERROR
                    _statusMessage.value = "انقطع اتصال البلوتوث مع المنافس."
                }
            }
        }
    }

    fun sendPacket(packet: DuelPacket) {
        val currentWriter = writer ?: return
        scope.launch {
            try {
                val encoded = BluetoothDuelProtocol.encode(packet)
                synchronized(currentWriter) {
                    currentWriter.write(encoded)
                    currentWriter.newLine()
                    currentWriter.flush()
                }
            } catch (_: IOException) {
                _connectionState.value = BluetoothConnectionState.ERROR
                _statusMessage.value = "تعذر إرسال البيانات عبر البلوتوث."
            }
        }
    }

    fun disconnect(keepStatus: Boolean = false) {
        ioJob?.cancel()
        ioJob = null
        try {
            serverSocket?.close()
        } catch (_: IOException) {
        }
        serverSocket = null
        try {
            writer?.close()
        } catch (_: IOException) {
        }
        writer = null
        try {
            activeSocket?.close()
        } catch (_: IOException) {
        }
        activeSocket = null
        _connectionState.value = BluetoothConnectionState.IDLE
        if (!keepStatus) {
            _statusMessage.value = ""
        }
    }

    fun release() {
        stopDiscovery()
        if (discoveryReceiverRegistered) {
            try {
                context.unregisterReceiver(discoveryReceiver)
            } catch (_: IllegalArgumentException) {
            }
            discoveryReceiverRegistered = false
        }
        disconnect()
    }
}
