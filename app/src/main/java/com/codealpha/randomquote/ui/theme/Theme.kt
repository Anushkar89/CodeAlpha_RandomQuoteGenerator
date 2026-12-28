package com.codealpha.randomquote.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = WarmCreamText,
    onPrimary = MidnightNavy,
    primaryContainer = DarkNavyElevated,
    onPrimaryContainer = WarmCreamText,
    secondary = MutedCreamText,
    onSecondary = MidnightNavy,
    secondaryContainer = DarkNavyElevated,
    onSecondaryContainer = WarmCreamText,
    tertiary = SoftGold,
    onTertiary = MidnightNavy,
    background = MidnightNavy,
    onBackground = WarmCreamText,
    surface = DarkNavySurface,
    onSurface = WarmCreamText,
    surfaceVariant = DarkNavyElevated,
    onSurfaceVariant = MutedCreamText,
    outline = DarkNavyBorder,
    outlineVariant = DarkNavyBorder
)

private val LightColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = SoftIvory,
    primaryContainer = RoyalNavy,
    onPrimaryContainer = WarmCream,
    secondary = SlateNavy,
    onSecondary = SoftIvory,
    secondaryContainer = CreamSurfaceVariant,
    onSecondaryContainer = DeepNavy,
    tertiary = AntiqueGold,
    onTertiary = SoftIvory,
    background = WarmCream,
    onBackground = DeepNavy,
    surface = SoftIvory,
    onSurface = DeepNavy,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = SlateNavy,
    outline = CreamBorder,
    outlineVariant = CreamBorder
)

@Composable
fun RandomQuoteGeneratorTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Kept false by default so the signature navy blue & warm cream theme is always shown
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
