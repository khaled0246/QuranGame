package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.model.QuizDomain

// Royal Aurora Dark Palette (Default — makes glowing buttons & gradients pop!)
val AuroraBgDeep = Color(0xFF070B1E)
val AuroraBgMid = Color(0xFF0E1636)
val AuroraSurface = Color(0xFF131D42)
val AuroraSurfaceElevated = Color(0xFF1B2856)
val AuroraSurfaceVariant = Color(0xFF233267)
val AuroraOnBg = Color(0xFFF3F6FF)
val AuroraOnMuted = Color(0xFFAAB8E0)
val AuroraOutline = Color(0xFF3E5291)
val AuroraOutlineSubtle = Color(0xFF28376B)

val NeonEmerald = Color(0xFF00E5A3)
val NeonEmeraldDark = Color(0xFF003B2A)
val NeonEmeraldContainer = Color(0xFF064438)
val RadiantGold = Color(0xFFFFC94D)
val RadiantGoldDark = Color(0xFF3F2800)
val RadiantGoldContainer = Color(0xFF4B3507)
val ElectricCyan = Color(0xFF38BDF8)
val ElectricCyanDark = Color(0xFF052B44)
val ElectricCyanContainer = Color(0xFF0E3A63)
val ElectricViolet = Color(0xFF9F7AEA)
val VividCoral = Color(0xFFFF4D7D)
val VividPink = Color(0xFFEC4899)

// Luminous Pearl & Jewel Light Palette
val PearlBg = Color(0xFFF0F4FF)
val PearlSurface = Color(0xFFFFFFFF)
val PearlSurfaceVariant = Color(0xFFE3ECFF)
val PearlOnBg = Color(0xFF111834)
val PearlOnMuted = Color(0xFF4C5B85)
val PearlOutline = Color(0xFFB5C4EA)
val PearlOutlineSubtle = Color(0xFFD5E0FA)

val JewelEmerald = Color(0xFF00A676)
val JewelEmeraldContainer = Color(0xFFC8F7E8)
val JewelEmeraldOnContainer = Color(0xFF003826)
val JewelAmber = Color(0xFFEA8C00)
val JewelAmberContainer = Color(0xFFFFEBC2)
val JewelAmberOnContainer = Color(0xFF422600)
val JewelIndigo = Color(0xFF4F46E5)
val JewelIndigoContainer = Color(0xFFE0E7FF)
val JewelIndigoOnContainer = Color(0xFF1E1B4B)

// Semantic Game Feedback Colors
val CorrectGreen = Color(0xFF00C982)
val WrongRed = Color(0xFFFF3B6B)
val BuzzerGoldGlow = Color(0xFFFFD447)
val StarGold = Color(0xFFFFC42E)

data class DomainVisualGradient(
    val start: Color,
    val end: Color,
    val glow: Color
)

fun domainGradient(domain: QuizDomain): DomainVisualGradient {
    return when (domain) {
        QuizDomain.ALL_MIXED -> DomainVisualGradient(Color(0xFFFF9F1C), Color(0xFFFF3E7F), Color(0xFFFFB703))
        QuizDomain.QURAN -> DomainVisualGradient(Color(0xFF00C896), Color(0xFF0EA5E9), Color(0xFF00E5A3))
        QuizDomain.TAFSIR -> DomainVisualGradient(Color(0xFF06B6D4), Color(0xFF3B82F6), Color(0xFF38BDF8))
        QuizDomain.FIQH -> DomainVisualGradient(Color(0xFF6366F1), Color(0xFFA855F7), Color(0xFF8B5CF6))
        QuizDomain.TAJWEED -> DomainVisualGradient(Color(0xFF10B981), Color(0xFF22D3EE), Color(0xFF34D399))
        QuizDomain.SEERAH -> DomainVisualGradient(Color(0xFFF59E0B), Color(0xFFEF4444), Color(0xFFFFB020))
        QuizDomain.HADITH -> DomainVisualGradient(Color(0xFF3B82F6), Color(0xFF8B5CF6), Color(0xFF60A5FA))
        QuizDomain.AQEEDAH -> DomainVisualGradient(Color(0xFF059669), Color(0xFF2DD4BF), Color(0xFF10B981))
        QuizDomain.PROPHETS -> DomainVisualGradient(Color(0xFFF97316), Color(0xFFEC4899), Color(0xFFFB7185))
        QuizDomain.HISTORY -> DomainVisualGradient(Color(0xFF0EA5E9), Color(0xFF6366F1), Color(0xFF38BDF8))
        QuizDomain.MANNERS_ADHKAR -> DomainVisualGradient(Color(0xFFEC4899), Color(0xFFFB7185), Color(0xFFF472B6))
    }
}
