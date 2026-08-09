package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val HighDensityColorScheme = lightColorScheme(
    primary = FlowPrimary,
    onPrimary = FlowOnPrimary,
    primaryContainer = FlowPrimaryContainer,
    onPrimaryContainer = FlowOnPrimaryContainer,
    secondary = FlowSecondary,
    secondaryContainer = FlowSecondaryContainer,
    onSecondaryContainer = FlowOnSecondaryContainer,
    tertiary = FlowTertiary,
    tertiaryContainer = FlowTertiaryContainer,
    onTertiaryContainer = FlowOnTertiaryContainer,
    background = FlowBackground,
    onBackground = FlowOnSurface,
    surface = FlowSurface,
    onSurface = FlowOnSurface,
    surfaceVariant = FlowSurfaceContainer,
    onSurfaceVariant = FlowOnSurfaceVariant,
    surfaceContainer = FlowSurfaceContainer,
    surfaceContainerLow = FlowSurfaceContainerLow,
    surfaceContainerHigh = FlowSurfaceContainerHigh,
    surfaceContainerHighest = FlowSurfaceContainerHighest,
    outline = FlowOutline,
    outlineVariant = FlowOutlineVariant,
    error = FlowError,
    errorContainer = FlowErrorContainer,
    onErrorContainer = FlowOnErrorContainer
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HighDensityColorScheme,
        typography = Typography,
        content = content
    )
}


