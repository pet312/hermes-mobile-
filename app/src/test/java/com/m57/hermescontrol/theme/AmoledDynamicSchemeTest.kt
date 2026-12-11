package com.m57.hermescontrol.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class AmoledDynamicSchemeTest {
    @Test
    fun `wallpaper accents do not replace dark AMOLED surfaces`() {
        val wallpaper = resolveColorScheme(ThemePreset.GARNET, true)
        val result = resolveAppColorScheme(ThemePreset.AMOLED, true, wallpaper)
        val amoled = resolveColorScheme(ThemePreset.AMOLED, true)

        assertEquals(Color.Black, result.background)
        assertEquals(Color.Black, result.surface)
        assertEquals(Color.Black, result.surfaceContainerLowest)
        assertEquals(amoled.surfaceContainerHigh, result.surfaceContainerHigh)
        assertEquals(amoled.onSurface, result.onSurface)
        assertEquals(amoled.error, result.error)
        assertEquals(wallpaper.primary, result.primary)
        assertEquals(wallpaper.onPrimary, result.onPrimary)
        assertEquals(wallpaper.primaryContainer, result.primaryContainer)
        assertEquals(wallpaper.secondary, result.secondary)
        assertEquals(wallpaper.tertiary, result.tertiary)
    }

    @Test
    fun `light mode and other presets retain the complete wallpaper scheme`() {
        val dark = resolveColorScheme(ThemePreset.NORD, true)
        val light = resolveColorScheme(ThemePreset.DEFAULT, false)

        assertSame(dark, resolveAppColorScheme(ThemePreset.DEFAULT, true, dark))
        assertSame(light, resolveAppColorScheme(ThemePreset.AMOLED, false, light))
    }

    @Test
    fun `no wallpaper support keeps the requested preset or its mode fallback`() {
        assertSame(
            resolveColorScheme(ThemePreset.AMOLED, true),
            resolveAppColorScheme(ThemePreset.AMOLED, true, null),
        )
        assertSame(
            resolveColorScheme(ThemePreset.DEFAULT, false),
            resolveAppColorScheme(ThemePreset.AMOLED, false, null),
        )
    }
}
