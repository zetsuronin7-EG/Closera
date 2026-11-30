package com.closera.app.ui.theme

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import com.closera.app.domain.model.AppLanguage
import java.util.Locale

private val CloseraLightColorScheme = lightColorScheme(
    primary = HarborTeal,
    onPrimary = Color.White,
    primaryContainer = HarborTealContainerLight,
    onPrimaryContainer = HarborTealDark,
    secondary = TerracottaCoral,
    onSecondary = Color.White,
    secondaryContainer = TerracottaContainerLight,
    onSecondaryContainer = TerracottaContainerDark,
    tertiary = SandGold,
    onTertiary = Color.White,
    tertiaryContainer = SandGoldContainerLight,
    onTertiaryContainer = SandGoldContainerDark,
    background = AlabasterCanvas,
    onBackground = InkCharcoal,
    surface = AlabasterCanvas,
    onSurface = InkCharcoal,
    surfaceVariant = LinenSurface,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = AlabasterCard,
    surfaceContainerLow = Color(0xFFF6F2EC),
    surfaceContainer = LinenSurface,
    surfaceContainerHigh = LinenSurfaceHigh,
    outline = OutlineWarm,
    outlineVariant = Color(0xFFE5DDD1),
    error = ErrorCrimson,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = ErrorContainerDark,
)

private val CloseraDarkColorScheme = darkColorScheme(
    primary = HarborTealLight,
    onPrimary = HarborTealDark,
    primaryContainer = HarborTealContainerDark,
    onPrimaryContainer = HarborTealContainerLight,
    secondary = TerracottaCoralLight,
    onSecondary = TerracottaContainerDark,
    secondaryContainer = TerracottaContainerDark,
    onSecondaryContainer = TerracottaContainerLight,
    tertiary = SandGoldLight,
    onTertiary = SandGoldContainerDark,
    tertiaryContainer = SandGoldContainerDark,
    onTertiaryContainer = SandGoldContainerLight,
    background = MidnightSlate,
    onBackground = IvoryText,
    surface = MidnightSlate,
    onSurface = IvoryText,
    surfaceVariant = MidnightSurface,
    onSurfaceVariant = IvoryMuted,
    surfaceContainerLowest = Color(0xFF0A1011),
    surfaceContainerLow = MidnightCard,
    surfaceContainer = MidnightSurface,
    surfaceContainerHigh = MidnightSurfaceHigh,
    outline = OutlineSlate,
    outlineVariant = Color(0xFF263638),
    error = ErrorCrimsonLight,
    onError = ErrorContainerDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorContainerLight,
)

@Composable
fun CloseraTheme(
    language: AppLanguage = AppLanguage.DEFAULT,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) CloseraDarkColorScheme else CloseraLightColorScheme
    val baseContext = LocalContext.current
    val baseConfig = LocalConfiguration.current

    val (localizedContext, localizedConfig) = remember(language, baseContext, baseConfig) {
        val locale = language.toLocale()
        Locale.setDefault(locale)
        val newConfig = Configuration(baseConfig).apply {
            setLocale(locale)
            setLayoutDirection(locale)
        }
        val newContext = baseContext.createConfigurationContext(newConfig)
        newContext to newConfig
    }

    CompositionLocalProvider(
        LocalContext provides localizedContext,
        LocalConfiguration provides localizedConfig,
        LocalLayoutDirection provides language.layoutDirection,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = CloseraTypography,
            shapes = CloseraShapes,
            content = content,
        )
    }
}
