package cl.nexus.avian.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ForestGreen = Color(0xFF1F5E3B)
val SoftGreen = Color(0xFFDDEBE2)
val LightGray = Color(0xFFF1F3F2)
val DarkGray = Color(0xFF2B2F2D)

private val Colors = lightColorScheme(
    primary = ForestGreen,
    onPrimary = Color.White,
    primaryContainer = SoftGreen,
    onPrimaryContainer = ForestGreen,
    background = Color.White,
    onBackground = DarkGray,
    surface = Color.White,
    onSurface = DarkGray,
    surfaceVariant = LightGray,
    onSurfaceVariant = DarkGray
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD0A5),
    onPrimary = Color(0xFF00391C),
    primaryContainer = Color(0xFF1F4A31),
    onPrimaryContainer = Color(0xFFDDEBE2),
    background = Color(0xFF111412),
    onBackground = Color(0xFFE2E6E3),
    surface = Color(0xFF111412),
    onSurface = Color(0xFFE2E6E3),
    surfaceVariant = Color(0xFF232825),
    onSurfaceVariant = Color(0xFFE2E6E3)
)

/** Sigue el modo claro u oscuro del celular. */
@Composable
fun AvianTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (isSystemInDarkTheme()) DarkColors else Colors, content = content)
}
