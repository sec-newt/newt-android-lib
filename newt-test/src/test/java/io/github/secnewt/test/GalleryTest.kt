package io.github.secnewt.test

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import io.github.secnewt.ui.CardTitle
import io.github.secnewt.ui.NewtAction
import io.github.secnewt.ui.NewtActionGrid
import io.github.secnewt.ui.NewtButton
import io.github.secnewt.ui.NewtChoice
import io.github.secnewt.ui.NewtFonts
import io.github.secnewt.ui.NewtInfo
import io.github.secnewt.ui.NewtLockedRow
import io.github.secnewt.ui.NewtLook
import io.github.secnewt.ui.NewtLookTheme
import io.github.secnewt.ui.NewtPalette
import io.github.secnewt.ui.NewtPickList
import io.github.secnewt.ui.NewtPrimaryButton
import io.github.secnewt.ui.NewtPromptLine
import io.github.secnewt.ui.NewtRuleHeading
import io.github.secnewt.ui.NewtSettingsCard
import io.github.secnewt.ui.NewtStateChip
import io.github.secnewt.ui.NewtStep
import io.github.secnewt.ui.NewtStepState
import io.github.secnewt.ui.NewtSteps
import io.github.secnewt.ui.NewtSummary
import io.github.secnewt.ui.NewtSwitchRow
import io.github.secnewt.ui.NewtTheme
import io.github.secnewt.ui.NewtTone
import io.github.secnewt.ui.NewtValueRow
import io.github.secnewt.ui.NewtWeather
import io.github.secnewt.ui.ScreenHeader
import io.github.secnewt.ui.SectionHeading
import io.github.secnewt.ui.SectionLabel
import io.github.secnewt.ui.StarOutline
import io.github.secnewt.ui.TabHeader
import io.github.secnewt.ui.litOutline
import io.github.secnewt.ui.neonFieldColors
import io.github.secnewt.ui.neonOutline
import io.github.secnewt.ui.newtStripe
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Every shared piece on one screen. A change to the library shows up in these screenshots
 * before any app sees it.
 */
private val CONDITIONS = listOf("CLEAR", "PARTLY_CLOUDY", "CLOUDY", "RAIN", "THUNDERSTORM", "SNOW", "FOG", "WIND")

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = RobolectricDeviceQualifiers.Pixel7)
class GalleryTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Composable
    private fun Gallery(transparent: Boolean = false) {
        Surface(color = if (transparent) androidx.compose.ui.graphics.Color.Transparent else MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                TabHeader("Tab title", onOpenSettings = {})
                ScreenHeader("Screen title", onBack = {})
                SectionHeading("Section heading")
                SectionLabel("Section label")
                Card(
                    border = neonOutline(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CardTitle("Card title")
                        Text("Reading text in Atkinson Hyperlegible.", style = MaterialTheme.typography.bodyLarge)
                        Text("555 0142 290", fontFamily = NewtFonts.Mono, style = MaterialTheme.typography.titleLarge)
                    }
                }
                // The one lit thing on a screen (the same as the card above in Tokyo Night).
                Card(
                    border = litOutline(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                ) {
                    Column(Modifier.padding(16.dp)) { CardTitle("Lit card: what you came for") }
                }
                OutlinedButton(onClick = {}, border = neonOutline()) {
                    Icon(StarOutline, contentDescription = null)
                    Text("  Outlined button")
                }
                OutlinedTextField(
                    value = "Text field",
                    onValueChange = {},
                    label = { Text("Label") },
                    colors = neonFieldColors(),
                )
                // Weather: every icon by day, sun and moon variants by night, and high/low colors.
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CONDITIONS.forEach { WeatherIcon(it, isDaytime = true) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("CLEAR", "PARTLY_CLOUDY").forEach { WeatherIcon(it, isDaytime = false) }
                    Text("↑ High 90°", color = NewtWeather.highColor(), fontFamily = NewtFonts.Mono, style = MaterialTheme.typography.titleLarge)
                    Text("↓ Low 75°", color = NewtWeather.lowColor(), fontFamily = NewtFonts.Mono, style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }

    @Composable
    private fun WeatherIcon(condition: String, isDaytime: Boolean) = Icon(
        painter = painterResource(NewtWeather.icon(condition, isDaytime)),
        contentDescription = NewtWeather.words(condition),
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(32.dp),
    )

    /** The terminal look: the same pieces in JetBrains Mono over scanlines and the ASCII newt. */
    @Composable
    private fun TerminalGallery() = NewtLookTheme(NewtLook.TERMINAL, host = "gallery") {
        Column {
            NewtPromptLine("gallery", "ls --all", title = "Gallery", modifier = Modifier.padding(horizontal = 16.dp))
            Gallery(transparent = true)
        }
    }

    /** Black ICE: the same pieces in the desktop's neon palette (dark mode only). */
    private val ice: @Composable (Boolean, @Composable () -> Unit) -> Unit =
        { d, c -> NewtTheme(darkTheme = d, palette = NewtPalette.BLACK_ICE, content = c) }

    @Test
    fun galleryIce() = composeRule.newtScreenshot("gallery-ice", dark = true, theme = ice) { Gallery() }

    @Test
    fun galleryIce200pct() = composeRule.newtScreenshot("gallery-ice-200pct", dark = true, fontScale = 2f, theme = ice) { Gallery() }

    @Test
    fun galleryIceTerminal() = composeRule.newtScreenshot("gallery-ice-terminal", dark = true, theme = ice) { TerminalGallery() }

    @Test
    fun settingsGalleryIce() = composeRule.newtScreenshot("settings-gallery-ice", dark = true, theme = ice) { SettingsGallery() }

    @Test
    fun choicesGalleryIce() = composeRule.newtScreenshot("choices-gallery-ice", dark = true, theme = ice) { ChoicesGallery() }

    @Test
    fun actionsGalleryIce() = composeRule.newtScreenshot("actions-gallery-ice", dark = true, theme = ice) { ActionsGallery() }

    /** Light mode has no Black ICE: it stays Tokyo Night Day. */
    @Test
    fun galleryIceLightIsTokyoDay() = composeRule.newtScreenshot("gallery-ice-light-is-tokyo-day", dark = false, theme = ice) { Gallery() }

    @Test
    fun galleryTerminalDark() = composeRule.newtScreenshot("gallery-terminal-dark", dark = true) { TerminalGallery() }

    @Test
    fun galleryTerminalLight() = composeRule.newtScreenshot("gallery-terminal-light", dark = false) { TerminalGallery() }

    @Test
    fun galleryDark() = composeRule.newtScreenshot("gallery-dark", dark = true) { Gallery() }

    @Test
    fun galleryLight() = composeRule.newtScreenshot("gallery-light", dark = false) { Gallery() }

    @Test
    fun galleryLargeText() = composeRule.newtScreenshot("gallery-200pct", dark = true, fontScale = 2f) { Gallery() }

    /** The settings pieces (UI refresh), in reading text. */
    @Composable
    private fun SettingsGallery(transparent: Boolean = false) = Column {
        Surface(color = if (transparent) androidx.compose.ui.graphics.Color.Transparent else MaterialTheme.colorScheme.background) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NewtRuleHeading("Today")
                NewtSettingsCard("Ring on silent", icon = Icons.Filled.Notifications) {
                    NewtSwitchRow("Favorites", checked = true, onCheckedChange = {}, hint = "At alarm volume")
                    NewtSwitchRow("Quiet hours", checked = false, onCheckedChange = {}, hint = "Only those two ring, at night")
                    NewtValueRow("Unknown callers", "Balanced", onClick = {})
                    NewtLockedRow("After 911", "Always", "Every call rings for an hour after you call 911.")
                    NewtInfo(details = "Numbers that look made up or copy yours.")
                }
            }
        }
    }

    @Test
    fun settingsGalleryDark() = composeRule.newtScreenshot("settings-gallery-dark", dark = true) { SettingsGallery() }

    @Test
    fun settingsGalleryLight() = composeRule.newtScreenshot("settings-gallery-light", dark = false) { SettingsGallery() }

    @Test
    fun settingsGallery200pct() = composeRule.newtScreenshot("settings-gallery-200pct", dark = true, fontScale = 2f) { SettingsGallery() }

    @Test
    fun settingsGalleryTerminalDark() = composeRule.newtScreenshot("settings-gallery-terminal-dark", dark = true) {
        NewtLookTheme(NewtLook.TERMINAL, host = "gallery") { SettingsGallery(transparent = true) }
    }

    /** Choices, chips, the summary box and the edge stripe (UI refresh), in reading text. */
    @Composable
    private fun ChoicesGallery(transparent: Boolean = false) = Column {
        Surface(color = if (transparent) androidx.compose.ui.graphics.Color.Transparent else MaterialTheme.colorScheme.background) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NewtSummary("Right now", "Favorites ring on silent. Spam is watched, not blocked.")
                NewtChoice(listOf(true, false), true, label = { if (it) "Watch" else "Block" }, onSelect = {})
                NewtChoice(
                    listOf("Off", "Balanced", "Strict"),
                    "Balanced",
                    label = { it },
                    onSelect = {},
                    explanation = "Suspicious numbers are silenced. Your contacts always ring.",
                )
                NewtPickList(
                    listOf("Quiet note", "Like a text", "Don't notify"),
                    "Quiet note",
                    label = { it },
                    hint = { if (it == "Quiet note") "\"Becca loved your message\"" else null },
                    onSelect = {},
                )
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    NewtStateChip("Ring", NewtTone.Good)
                    NewtStateChip("Silence", NewtTone.Info)
                    NewtStateChip("Block", NewtTone.Danger)
                    NewtStateChip("2", NewtTone.Neutral)
                }
                Text(
                    "Likely spam · missed 5:00 PM",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.newtStripe(MaterialTheme.colorScheme.error).padding(12.dp),
                )
            }
        }
    }

    @Test
    fun choicesGalleryDark() = composeRule.newtScreenshot("choices-gallery-dark", dark = true) { ChoicesGallery() }

    @Test
    fun choicesGalleryLight() = composeRule.newtScreenshot("choices-gallery-light", dark = false) { ChoicesGallery() }

    @Test
    fun choicesGallery200pct() = composeRule.newtScreenshot("choices-gallery-200pct", dark = true, fontScale = 2f) { ChoicesGallery() }

    @Test
    fun choicesGalleryTerminalDark() = composeRule.newtScreenshot("choices-gallery-terminal-dark", dark = true) {
        NewtLookTheme(NewtLook.TERMINAL, host = "gallery") { ChoicesGallery(transparent = true) }
    }

    /** Worded buttons, the action grid and first-run steps (UI refresh), in reading text. */
    @Composable
    private fun ActionsGallery(transparent: Boolean = false) = Column {
        Surface(color = if (transparent) androidx.compose.ui.graphics.Color.Transparent else MaterialTheme.colorScheme.background) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                NewtPrimaryButton("Directions", onClick = {}, tone = NewtTone.Good, large = true, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NewtPrimaryButton("Voice on", onClick = {}, modifier = Modifier.weight(1f))
                    NewtPrimaryButton("End", onClick = {}, tone = NewtTone.Danger, modifier = Modifier.weight(1f))
                }
                NewtButton("Test the voice", onClick = {}, modifier = Modifier.fillMaxWidth())
                NewtActionGrid(
                    listOf(
                        NewtAction("Unfavorite", {}, hint = "Stays in All apps"),
                        NewtAction("To folder", {}),
                        NewtAction("Move up", {}),
                        NewtAction("Move down", {}),
                        NewtAction("Search words", {}, hint = "Like \"bank\""),
                        NewtAction("Hide", {}, hint = "Search still finds it"),
                    ),
                )
                NewtSteps(
                    listOf(
                        NewtStep("Install a map app", NewtStepState.Done, hint = "Organic Maps found"),
                        NewtStep("Turn on link opening", NewtStepState.Now, hint = "One time.", action = {
                            NewtPrimaryButton("Turn on", onClick = {}, modifier = Modifier.fillMaxWidth())
                        }),
                        NewtStep("Try it", NewtStepState.ToDo, hint = "Tap any maps link"),
                    ),
                )
            }
        }
    }

    @Test
    fun actionsGalleryDark() = composeRule.newtScreenshot("actions-gallery-dark", dark = true) { ActionsGallery() }

    @Test
    fun actionsGalleryLight() = composeRule.newtScreenshot("actions-gallery-light", dark = false) { ActionsGallery() }

    @Test
    fun actionsGallery200pct() = composeRule.newtScreenshot("actions-gallery-200pct", dark = true, fontScale = 2f) { ActionsGallery() }

    @Test
    fun actionsGalleryTerminalDark() = composeRule.newtScreenshot("actions-gallery-terminal-dark", dark = true) {
        NewtLookTheme(NewtLook.TERMINAL, host = "gallery") { ActionsGallery(transparent = true) }
    }
}
