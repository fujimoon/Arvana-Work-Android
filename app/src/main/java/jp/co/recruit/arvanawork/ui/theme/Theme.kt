package jp.co.recruit.arvanawork.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = ArvanaBlue,
    onPrimary = ArvanaWhite,
    primaryContainer = ArvanaNavyLight,
    onPrimaryContainer = ArvanaNavy,
    secondary = ArvanaAccent,
    onSecondary = ArvanaWhite,
    background = ArvanaLightBg,
    onBackground = ArvanaText,
    surface = ArvanaWhite,
    onSurface = ArvanaText,
    surfaceVariant = ArvanaLightBg,
    onSurfaceVariant = ArvanaGray,
    outline = ArvanaNavyMedium,
    error = ErrorRed,
)

@Composable
fun ArvanaWorkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = ArvanaNavy.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
