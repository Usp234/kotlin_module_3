package com.example.kotlinmodule3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.example.kotlinmodule3.R

@OptIn(ExperimentalTextApi::class)
private val GolosText = FontFamily(
    Font(R.font.golos_text, FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.golos_text, FontWeight.Medium, variationSettings = FontVariation.Settings(FontVariation.weight(500))),
    Font(R.font.golos_text, FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.golos_text, FontWeight.Bold, variationSettings = FontVariation.Settings(FontVariation.weight(700))),
)

private val defaults = Typography()

val AppTypography = defaults.copy(
    displaySmall = defaults.displaySmall.copy(fontFamily = GolosText, fontWeight = FontWeight.SemiBold),
    headlineMedium = defaults.headlineMedium.copy(fontFamily = GolosText, fontWeight = FontWeight.SemiBold),
    headlineSmall = defaults.headlineSmall.copy(fontFamily = GolosText, fontWeight = FontWeight.SemiBold),
    titleLarge = defaults.titleLarge.copy(fontFamily = GolosText, fontWeight = FontWeight.SemiBold),
    titleMedium = defaults.titleMedium.copy(fontFamily = GolosText, fontWeight = FontWeight.SemiBold),
    bodyLarge = defaults.bodyLarge.copy(fontFamily = GolosText),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = GolosText),
    labelLarge = defaults.labelLarge.copy(fontFamily = GolosText),
)
