package com.example.model

enum class RevelationType(val arabicLabel: String) {
    MAKKI("مكية"),
    MADANI("مدنية")
}

data class SurahInfo(
    val number: Int,
    val arabicName: String,
    val ayahCount: Int,
    val revelationType: RevelationType,
    val juzStart: Int,
    val openingHint: String,
    val themeSummary: String
)
