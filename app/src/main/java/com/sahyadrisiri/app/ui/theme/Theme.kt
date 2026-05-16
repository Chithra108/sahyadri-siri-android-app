package com.sahyadrisiri.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Siri Blue palette – mirrors Tailwind siri-blue-* from web app ──────────
val SiriBlue50  = Color(0xFFEFF6FF)
val SiriBlue100 = Color(0xFFDBEAFE)
val SiriBlue200 = Color(0xFFBFD8FD)
val SiriBlue300 = Color(0xFF93C5FD)
val SiriBlue400 = Color(0xFF60A5FA)
val SiriBlue500 = Color(0xFF3B82F6)
val SiriBlue600 = Color(0xFF2563EB)
val SiriBlue700 = Color(0xFF1D4ED8)
val SiriBlue800 = Color(0xFF1E40AF)
val SiriBlue900 = Color(0xFF1E3A8A)

val Emerald50  = Color(0xFFECFDF5)
val Emerald100 = Color(0xFFD1FAE5)
val Emerald600 = Color(0xFF059669)
val Emerald700 = Color(0xFF047857)

val Amber50  = Color(0xFFFFFBEB)
val Amber500 = Color(0xFFF59E0B)
val Amber600 = Color(0xFFD97706)

val Red500 = Color(0xFFEF4444)

// Health index colours – matches getHealthColor() in utils.ts
fun healthColor(score: Double): Color = when {
    score >= 80 -> Color(0xFF3B82F6)  // Pristine – blue
    score >= 60 -> Color(0xFF60A5FA)  // Good – light blue
    score >= 40 -> Color(0xFFFBBF24)  // Warning – yellow
    score >= 20 -> Color(0xFF92400E)  // Poor – brown
    else        -> Color(0xFF451A03)  // Critical – dark brown
}

private val LightColors = lightColorScheme(
    primary        = SiriBlue600,
    onPrimary      = Color.White,
    primaryContainer    = SiriBlue100,
    onPrimaryContainer  = SiriBlue900,
    secondary      = Emerald600,
    onSecondary    = Color.White,
    background     = SiriBlue50,
    onBackground   = SiriBlue900,
    surface        = Color.White,
    onSurface      = SiriBlue900,
    surfaceVariant = SiriBlue100,
    outline        = SiriBlue200,
    error          = Red500,
    onError        = Color.White
)

@Composable
fun SahyadriSiriTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
