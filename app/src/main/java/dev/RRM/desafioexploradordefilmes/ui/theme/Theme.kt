package dev.RRM.desafioexploradordefilmes.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

)
private val AppDarkColorScheme = darkColorScheme(
    primary = ColorBackground,
    background = ColorBackground,
    surface = Color(0xFF1A1B2D),
    onPrimary = ColorTextPrimary,
    onBackground = ColorTextPrimary,
    onSurface = ColorTextPrimary,
    tertiary = ColorRatingStar
)

@Composable
fun DesafioExploradorDeFilmesTheme(
    darkTheme: Boolean = true,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> AppDarkColorScheme
        else -> AppDarkColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}