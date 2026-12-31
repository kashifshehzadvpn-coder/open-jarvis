package com.openjarvis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object VoidColor {
    val Void950 = Color(0xFF050508)
    val Void900 = Color(0xFF0B0B12)
    val Void800 = Color(0xFF12121E)
    val Void700 = Color(0xFF1B1B2A)
    val Void600 = Color(0xFF26263A)
    val BorderSubtle = Color(0xFF2A2A3E)
    val BorderGlow = Color(0xFF7C5CFF)
    val Violet = Color(0xFF8B5CF6)
    val VioletDim = Color(0xFF5B21B6)
    val Cyan = Color(0xFF22D3EE)
    val Green = Color(0xFF34D399)
    val Amber = Color(0xFFFBBF24)
    val Red = Color(0xFFF87171)
    val TextPrimary = Color(0xFFF4F4F8)
    val TextSecondary = Color(0xFFA1A1B5)
    val TextDisabled = Color(0xFF5C5C70)
}

private val VoidColorScheme = darkColorScheme(
    primary = VoidColor.Violet,
    secondary = VoidColor.Cyan,
    background = VoidColor.Void950,
    surface = VoidColor.Void900,
    onPrimary = Color.White,
    onBackground = VoidColor.TextPrimary,
    onSurface = VoidColor.TextPrimary
)

@Composable
fun OpenJarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = VoidColorScheme, content = content)
}
