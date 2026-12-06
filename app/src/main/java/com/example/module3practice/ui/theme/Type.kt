package com.example.module3practice.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily

// Здесь используется системный SansSerif, чтобы проект собирался сразу.
// Для полного выполнения пункта о Google Fonts добавьте .ttf в res/font
// и замените FontFamily.SansSerif на FontFamily(Font(R.font.your_font)).
private val AppFont = FontFamily.SansSerif

val AppTypography = Typography().let { base ->
    base.copy(
        headlineLarge = base.headlineLarge.copy(fontFamily = AppFont),
        titleLarge = base.titleLarge.copy(fontFamily = AppFont),
        bodyLarge = base.bodyLarge.copy(fontFamily = AppFont),
        bodyMedium = base.bodyMedium.copy(fontFamily = AppFont)
    )
}
