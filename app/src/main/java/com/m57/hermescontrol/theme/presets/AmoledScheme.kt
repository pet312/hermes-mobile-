package com.m57.hermescontrol.theme.presets

import androidx.compose.ui.graphics.Color
import com.m57.hermescontrol.theme.HermesStatusColors
import com.m57.hermescontrol.theme.PaletteColors
import com.m57.hermescontrol.theme.buildThemeDarkOnly

// True-black canvas with a restrained violet, mint and blue accent family.
private val AmoledFloor = Color(0xFF000000)
private val AmoledContainer = Color(0xFF101014)
private val AmoledContainerHigh = Color(0xFF1C1C22)
private val AmoledContainerHighest = Color(0xFF282830)
private val AmoledOutline = Color(0xFF92919D)
private val AmoledOutlineVariant = Color(0xFF41414B)
private val AmoledTextDim = Color(0xFFBDBCC8)
private val AmoledTextBright = Color(0xFFF4F2FA)
private val AmoledPrimary = Color(0xFFCBB9FF)
private val AmoledPrimaryContainer = Color(0xFF332751)
private val AmoledSecondary = Color(0xFF9BE4D0)
private val AmoledSecondaryContainer = Color(0xFF173C34)
private val AmoledTertiary = Color(0xFFA8C8FF)
private val AmoledTertiaryContainer = Color(0xFF20334D)
private val AmoledInversePrimary = Color(0xFF594490)
private val AmoledSuccess = Color(0xFF87DCA1)
private val AmoledWarning = Color(0xFFF5CD77)
private val AmoledError = Color(0xFFFFB4AB)

/**
 * AMOLED: pure black on the canvas, slightly elevated neutral panels, and
 * high-contrast accents. Wallpaper colors can replace the accents without
 * replacing the black canvas. Light mode still falls back to Default.
 */
val AmoledTheme =
    buildThemeDarkOnly(
        dark =
            PaletteColors(
                primary = AmoledPrimary,
                onPrimary = AmoledFloor,
                primaryContainer = AmoledPrimaryContainer,
                onPrimaryContainer = AmoledPrimary,
                secondary = AmoledSecondary,
                onSecondary = AmoledFloor,
                secondaryContainer = AmoledSecondaryContainer,
                onSecondaryContainer = AmoledSecondary,
                tertiary = AmoledTertiary,
                onTertiary = AmoledFloor,
                tertiaryContainer = AmoledTertiaryContainer,
                onTertiaryContainer = AmoledTertiary,
                background = AmoledFloor,
                onBackground = AmoledTextBright,
                surface = AmoledFloor,
                onSurface = AmoledTextBright,
                surfaceVariant = AmoledContainerHigh,
                onSurfaceVariant = AmoledTextDim,
                surfaceDim = AmoledFloor,
                surfaceBright = AmoledContainerHighest,
                primaryFixed = AmoledPrimary,
                primaryFixedDim = AmoledPrimary,
                onPrimaryFixed = AmoledFloor,
                onPrimaryFixedVariant = AmoledFloor,
                secondaryFixed = AmoledSecondary,
                secondaryFixedDim = AmoledSecondary,
                onSecondaryFixed = AmoledFloor,
                onSecondaryFixedVariant = AmoledFloor,
                tertiaryFixed = AmoledTertiary,
                tertiaryFixedDim = AmoledTertiary,
                onTertiaryFixed = AmoledFloor,
                onTertiaryFixedVariant = AmoledFloor,
                surfaceContainerLowest = AmoledFloor,
                surfaceContainerLow = AmoledContainer,
                surfaceContainer = AmoledContainer,
                surfaceContainerHigh = AmoledContainerHigh,
                surfaceContainerHighest = AmoledContainerHighest,
                inverseSurface = AmoledTextBright,
                inverseOnSurface = AmoledFloor,
                inversePrimary = AmoledInversePrimary,
                outline = AmoledOutline,
                outlineVariant = AmoledOutlineVariant,
                scrim = AmoledFloor,
                status =
                    HermesStatusColors(
                        success = AmoledSuccess,
                        successContainer = AmoledContainerHigh,
                        onSuccess = AmoledFloor,
                        warning = AmoledWarning,
                        warningContainer = AmoledContainerHigh,
                        onWarning = AmoledFloor,
                        error = AmoledError,
                        errorContainer = AmoledContainerHigh,
                        onError = AmoledFloor,
                        onErrorContainer = AmoledError,
                        info = AmoledTertiary,
                        infoContainer = AmoledContainerHigh,
                        onInfo = AmoledFloor,
                    ),
            ),
    )
