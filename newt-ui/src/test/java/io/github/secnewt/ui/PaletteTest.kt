package io.github.secnewt.ui

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Black ICE against the house rule: 7:1 for anything read, 3:1 for outlines. */
class PaletteTest {

    private val grounds = listOf(
        "background" to NewtIce.background,
        "card" to NewtIce.surfaceContainerLow,
        "sheet" to NewtIce.surfaceContainer,
        "lifted card" to NewtIce.surfaceContainerHigh,
    )

    @Test
    fun everyBlackIceTextColorIsSevenToOne() {
        val texts = listOf(
            "text" to NewtIce.onSurface,
            "muted text" to NewtIce.onSurfaceVariant,
            "cyan" to NewtIce.primary,
            "purple" to NewtIce.secondary,
            "blue" to NewtIce.tertiary,
            "red" to NewtIce.error,
            "green" to NewtIceColors.green,
            "amber" to NewtIceColors.amber,
        ) + NewtTone.entries.map { "tone $it" to toneColor(it, NewtIce, dark = true, ice = true) }
        for ((name, color) in texts) {
            for ((where, ground) in grounds) {
                val ratio = contrastRatio(color, ground)
                assertTrue("$name on $where is $ratio:1", ratio >= 7f)
            }
        }
    }

    @Test
    fun darkTextOnBlackIceFillsIsSevenToOne() {
        val fills = listOf(
            NewtIce.primary to NewtIce.onPrimary,
            NewtIce.secondary to NewtIce.onSecondary,
            NewtIce.tertiary to NewtIce.onTertiary,
            NewtIce.error to NewtIce.onError,
        ) + (gradientStops(NewtIce, ice = true) + NewtIceColors.green).map { it to onGradient(dark = true) }
        for ((fill, on) in fills) {
            val ratio = contrastRatio(on, fill)
            assertTrue("text on a fill is $ratio:1", ratio >= 7f)
        }
    }

    @Test
    fun blackIceOutlinesAreThreeToOne() {
        val edges: List<Color> = NewtIceColors.calm + NewtIceColors.lit + NewtIce.outline + NewtIce.outlineVariant
        for (edge in edges) {
            for ((where, ground) in grounds.take(2)) {
                val ratio = contrastRatio(edge, ground)
                assertTrue("an outline on $where is $ratio:1", ratio >= 3f)
            }
        }
    }

    @Test
    fun tokyoNightKeepsItsGradientAndGreen() {
        assertEquals(listOf(NewtNight.primary, NewtNight.secondary), gradientStops(NewtNight, ice = false))
        assertEquals(Color(0xFF9ECE6A), toneColor(NewtTone.Good, NewtNight, dark = true))
    }

    @Test
    fun unknownPaletteNamesAreTokyoNight() {
        assertEquals(NewtPalette.BLACK_ICE, NewtPalette.named("BLACK_ICE"))
        assertEquals(NewtPalette.TOKYO, NewtPalette.named("TOKYO"))
        assertEquals(NewtPalette.TOKYO, NewtPalette.named("DSOTM"))
        assertEquals(NewtPalette.TOKYO, NewtPalette.named(null))
    }
}
