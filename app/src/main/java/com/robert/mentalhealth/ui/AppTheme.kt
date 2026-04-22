package com.robert.mentalhealth.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BrandTeal = Color(0xFF5E8B88)
private val DeepTeal = Color(0xFF2D4746)

private val LightColorScheme = lightColorScheme(
    primary = BrandTeal,
    onPrimary = Color.White,
    primaryContainer = BrandTeal.copy(alpha = 0.15f),
    onPrimaryContainer = DeepTeal,
    
    secondary = Color(0xFF8CAEAC),
    onSecondary = Color.White,
    
    background = Color(0xFFF7F9FA),
    surface = Color.White,
    onSurface = DeepTeal
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF82B1AE),
    onPrimary = Color(0xFF1D2E2D),
    primaryContainer = Color(0xFF2D4746),
    onPrimaryContainer = Color(0xFFE0F2F1),
    
    secondary = Color(0xFF8CAEAC),
    onSecondary = Color(0xFF1D2E2D),
    
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE0F2F1)
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
