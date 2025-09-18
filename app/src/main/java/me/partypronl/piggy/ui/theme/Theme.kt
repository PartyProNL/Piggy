package me.partypronl.piggy.ui.theme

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
    surfaceContainerHighest = White100,
    onSurface = White0,
    inverseOnSurface = White40,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    errorContainer = ErrorContainer,
    onErrorContainer = OnErrorContainer,
    surfaceVariant = White70,
    onSurfaceVariant = White30,
)

private val LightColorScheme = lightColorScheme(
    surfaceContainerHighest = White100,
    onSurface = White0,
    inverseOnSurface = White40,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    errorContainer = ErrorContainer,
    onErrorContainer = OnErrorContainer,
    surfaceVariant = White70,
    onSurfaceVariant = White30,
)

@Composable
fun PiggyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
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
