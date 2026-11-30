package com.abroadsathi.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val EmeraldPrimary = Color(0xFF16A34A)
val EmeraldDark = Color(0xFF15803D)
val EmeraldLight = Color(0xFFDCFCE7)
val VerdictYellow = Color(0xFFCA8A04)
val VerdictYellowBg = Color(0xFFFEF9C3)
val VerdictRed = Color(0xFFDC2626)
val VerdictRedBg = Color(0xFFFEE2E2)
val SurfaceBg = Color(0xFFF9FAFB)

private val LightColors = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldLight,
    onPrimaryContainer = EmeraldDark,
    background = SurfaceBg,
    onBackground = Color(0xFF111827),
    surface = Color.White,
    onSurface = Color(0xFF111827)
)

@Composable
fun AbroadSathiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
