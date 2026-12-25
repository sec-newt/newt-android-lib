package io.github.secnewt.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import io.github.secnewt.ui.R

/**
 * Fonts, all bundled (no downloads), shared by every Newt app:
 * Chakra Petch for screen titles only, Atkinson Hyperlegible (designed for low vision)
 * for everything you read, and JetBrains Mono for numbers so digits line up.
 */
object NewtFonts {
    val Display = FontFamily(
        Font(R.font.chakra_semibold, FontWeight.SemiBold),
        Font(R.font.chakra_bold, FontWeight.Bold),
    )
    val Body = FontFamily(
        Font(R.font.atkinson_regular, FontWeight.Normal),
        Font(R.font.atkinson_bold, FontWeight.Bold),
    )
    val Mono = FontFamily(
        Font(
            R.font.jetbrains_mono,
            FontWeight.Medium,
            variationSettings = FontVariation.Settings(FontVariation.weight(500)),
        ),
        Font(
            R.font.jetbrains_mono,
            FontWeight.Bold,
            variationSettings = FontVariation.Settings(FontVariation.weight(700)),
        ),
    )
}

// Tokyo Night on true black. Text and accents stay at or above 7:1 against the background;
// neon is for outlines and highlights, never behind text you have to read. See NEWT_STYLE.md.

/** The dark color scheme, for apps that build on it (like Newt Home's terminal colors). */
val NewtNight = darkColorScheme(
    primary = Color(0xFF85ABF8),
    onPrimary = Color(0xFF0B0C14),
    primaryContainer = Color(0xFF253055),
    onPrimaryContainer = Color(0xFFDCE3FF),
    secondary = Color(0xFFBB9AF7),
    onSecondary = Color(0xFF14091F),
    secondaryContainer = Color(0xFF2E2552),
    onSecondaryContainer = Color(0xFFEDE4FF),
    tertiary = Color(0xFF7DCFFF),
    onTertiary = Color(0xFF041520),
    background = Color(0xFF050608),
    onBackground = Color(0xFFE2E6FF),
    surface = Color(0xFF050608),
    onSurface = Color(0xFFE2E6FF),
    surfaceVariant = Color(0xFF161925),
    onSurfaceVariant = Color(0xFFB4BBDD),
    surfaceContainerLowest = Color(0xFF050608),
    surfaceContainerLow = Color(0xFF0E1018),
    surfaceContainer = Color(0xFF12141E),
    surfaceContainerHigh = Color(0xFF161925),
    surfaceContainerHighest = Color(0xFF1C2030),
    outline = Color(0xFF565F89),
    outlineVariant = Color(0xFF2A2F45),
    error = Color(0xFFFF7A93),
    onError = Color(0xFF1F0610),
)

/**
 * Black ICE: the desktop's neon theme, for dark mode ([NewtPalette.BLACK_ICE]). Cyan leads,
 * purple and electric blue follow. Every text color keeps 7:1 on the background and on lifted
 * cards (PaletteTest checks each one), which is why the purple, blue and red are a little
 * brighter than the desktop's: there they only ever sit on the background.
 */
val NewtIce = darkColorScheme(
    primary = Color(0xFF00F0FF),
    onPrimary = Color(0xFF03121A),
    primaryContainer = Color(0xFF0B3A4A),
    onPrimaryContainer = Color(0xFFD6FBFF),
    secondary = Color(0xFFCB9BFF),
    onSecondary = Color(0xFF14091F),
    secondaryContainer = Color(0xFF2F2452),
    onSecondaryContainer = Color(0xFFEFE4FF),
    tertiary = Color(0xFF74ADFF),
    onTertiary = Color(0xFF041520),
    background = Color(0xFF05070C),
    onBackground = Color(0xFFE6F7FF),
    surface = Color(0xFF05070C),
    onSurface = Color(0xFFE6F7FF),
    surfaceVariant = Color(0xFF131B2B),
    onSurfaceVariant = Color(0xFFA9BBD3),
    surfaceContainerLowest = Color(0xFF05070C),
    surfaceContainerLow = Color(0xFF0C111C),
    surfaceContainer = Color(0xFF0F1522),
    surfaceContainerHigh = Color(0xFF131B2B),
    surfaceContainerHighest = Color(0xFF182236),
    outline = Color(0xFF5F7391),
    outlineVariant = Color(0xFF4566A8),
    error = Color(0xFFFF8494),
    onError = Color(0xFF1F0610),
)

/**
 * Black ICE's colors that Material has no slot for. Outlines aren't text, so they're held to
 * 3:1, not 7:1: [calm] is the steel-to-teal on everything, [lit] the desktop's neon border,
 * kept for the one thing a screen is about (see [litOutline]).
 */
object NewtIceColors {
    val calm = listOf(Color(0xFF4A6FB5), Color(0xFF1F8F9E))
    val lit = listOf(Color(0xFF39FF5A), Color(0xFF00F0FF), Color(0xFF5B9DFF), Color(0xFFA855FF), Color(0xFFFF2BD6))

    /** Acid green: the prompt, and "go" or "good". */
    val green = Color(0xFF39FF5A)

    /** Amber: warnings and "getting low". */
    val amber = Color(0xFFFFB340)
}

/** Which colors the dark theme uses. Light mode is always Tokyo Night Day. */
enum class NewtPalette {
    /** Tokyo Night on true black: what Newt apps have always worn. */
    TOKYO,

    /** The desktop's Black ICE: neon cyan and green on near-black. */
    BLACK_ICE,
    ;

    companion object {
        /** A saved or shared name back to a palette; anything unknown is Tokyo Night. */
        fun named(name: String?): NewtPalette = entries.firstOrNull { it.name == name } ?: TOKYO
    }
}

/**
 * The palette showing right now: [NewtPalette.BLACK_ICE] only when it's chosen and the phone
 * is in dark mode. Set by [NewtTheme].
 */
val LocalNewtPalette = staticCompositionLocalOf { NewtPalette.TOKYO }

/** Whether Black ICE is showing. */
@Composable
@ReadOnlyComposable
fun blackIce(): Boolean = LocalNewtPalette.current == NewtPalette.BLACK_ICE

// Tokyo Night Day, for when the phone is in light mode.

/** The light color scheme. */
val NewtDay = lightColorScheme(
    primary = Color(0xFF1A43A3),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE3FF),
    onPrimaryContainer = Color(0xFF0B1B4A),
    secondary = Color(0xFF5E33B0),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE6DCFF),
    onSecondaryContainer = Color(0xFF1E0A45),
    tertiary = Color(0xFF00597A),
    onTertiary = Color.White,
    background = Color.White,
    onBackground = Color(0xFF1A1B26),
    surface = Color.White,
    onSurface = Color(0xFF1A1B26),
    surfaceVariant = Color(0xFFECEEF6),
    onSurfaceVariant = Color(0xFF2F3549),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF6F7FB),
    surfaceContainer = Color(0xFFF0F2F8),
    surfaceContainerHigh = Color(0xFFECEEF6),
    surfaceContainerHighest = Color(0xFFE4E7F1),
    outline = Color(0xFF6B7194),
    outlineVariant = Color(0xFFCDD1E3),
    error = Color(0xFF94102A),
    onError = Color.White,
)

private val Base = Typography()

/**
 * Newt text styles: Chakra Petch for big titles, Atkinson Hyperlegible for reading. No reading
 * style is under 16sp (names and row titles 19–21sp); the phone's own font size applies on top.
 */
val NewtTypography = Typography(
    displayLarge = Base.displayLarge.copy(fontFamily = NewtFonts.Display),
    displayMedium = Base.displayMedium.copy(fontFamily = NewtFonts.Display),
    displaySmall = Base.displaySmall.copy(fontFamily = NewtFonts.Display),
    headlineLarge = Base.headlineLarge.copy(fontFamily = NewtFonts.Display),
    headlineMedium = Base.headlineMedium.copy(fontFamily = NewtFonts.Display),
    headlineSmall = Base.headlineSmall.copy(fontFamily = NewtFonts.Display),
    titleLarge = Base.titleLarge.reading(21),
    titleMedium = Base.titleMedium.reading(19),
    titleSmall = Base.titleSmall.reading(17),
    bodyLarge = Base.bodyLarge.reading(17),
    bodyMedium = Base.bodyMedium.reading(16),
    bodySmall = Base.bodySmall.reading(16),
    labelLarge = Base.labelLarge.reading(16),
    labelMedium = Base.labelMedium.reading(16),
    labelSmall = Base.labelSmall.reading(16),
)

/** The same as [NewtTypography] since 2.0.0. */
@Deprecated("Same as NewtTypography since 2.0.0", ReplaceWith("NewtTypography"))
val NewtReadingTypography: Typography get() = NewtTypography

private fun TextStyle.reading(sp: Int) =
    copy(fontFamily = NewtFonts.Body, fontSize = sp.sp, lineHeight = (sp * 1.3f).sp)

/**
 * Shows [content] with the 16sp-floor text styles (in JetBrains Mono in the terminal look). Not
 * needed since 2.0.0: [NewtTheme] has the floor already.
 */
@Deprecated("Not needed since 2.0.0: NewtTheme has the 16sp floor")
@Composable
fun NewtReadingText(content: @Composable () -> Unit) {
    val typography = if (terminalLook()) terminalTypography(NewtTypography) else NewtTypography
    MaterialTheme(colorScheme = MaterialTheme.colorScheme, typography = typography, content = content)
}

/**
 * The Newt theme. [palette] follows Newt Home's `ice on` / `ice off` by itself in apps that
 * can read Newt Home's look (see [NewtFamilyLook]); everywhere else it's Tokyo Night. Pass
 * one to pin it. Black ICE is dark mode only.
 */
@Composable
fun NewtTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    palette: NewtPalette = rememberFamilyPalette(),
    content: @Composable () -> Unit,
) {
    val ice = darkTheme && palette == NewtPalette.BLACK_ICE
    CompositionLocalProvider(LocalNewtPalette provides if (ice) NewtPalette.BLACK_ICE else NewtPalette.TOKYO) {
        MaterialTheme(
            colorScheme = when {
                ice -> NewtIce
                darkTheme -> NewtNight
                else -> NewtDay
            },
            typography = NewtTypography,
            content = content,
        )
    }
}
