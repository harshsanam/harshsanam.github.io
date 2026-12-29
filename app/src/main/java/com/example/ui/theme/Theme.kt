package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val HarshSanamColorScheme = darkColorScheme(
    primary = PrimaryPurple,
    onPrimary = PureWhite,
    primaryContainer = DeepPurpleContainer,
    onPrimaryContainer = SoftLavender,
    secondary = AccentViolet,
    onSecondary = ObsidianBackground,
    secondaryContainer = ElevatedSurface,
    onSecondaryContainer = PureWhite,
    tertiary = SoftLavender,
    onTertiary = ObsidianBackground,
    background = ObsidianBackground,
    onBackground = PureWhite,
    surface = SecondaryBackground,
    onSurface = PureWhite,
    surfaceVariant = ElevatedSurface,
    onSurfaceVariant = SecondaryText,
    surfaceContainerLowest = ObsidianBackground,
    surfaceContainerLow = DeepVoidSurface,
    surfaceContainer = SecondaryBackground,
    surfaceContainerHigh = ElevatedSurface,
    surfaceContainerHighest = HighestSurface,
    outline = HairlineBorder,
    outlineVariant = AccentHairline,
)

private val HarshSanamShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun HarshSanamTheme(
    content: @Composable () -> Unit,
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = false
                controller.isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = HarshSanamColorScheme,
        typography = Typography,
        shapes = HarshSanamShapes,
        content = content,
    )
}
