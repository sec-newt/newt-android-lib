package io.github.secnewt.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Screen title with a large back button. */
@Composable
fun ScreenHeader(title: String, onBack: () -> Unit) {
    // In the terminal look, each screen opens with its own terminal line.
    NewtPromptLine(LocalNewtHost.current, NewtLook.command(title), title = null)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.semantics { heading() },
        )
    }
}

/** Title inside a card: the squared-off display face in the cyan accent. */
@Composable
fun CardTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        fontFamily = if (terminalLook()) NewtFonts.Mono else NewtFonts.Display,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.5.sp,
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.semantics { heading() },
    )
}

/** A section's label: "TODAY ————" in capitals with a rule after it (see [NewtRuleHeading]). */
@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) = NewtRuleHeading(text, modifier)

/** Large heading that starts a group of settings. */
@Composable
fun SectionHeading(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        fontFamily = if (terminalLook()) NewtFonts.Mono else NewtFonts.Display,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier.semantics { heading() },
    )
}

/**
 * The one outline style used everywhere (cards, keys, outlined buttons): a thin
 * Tokyo Night blue-to-purple gradient, or Black ICE's calm steel-to-teal. Colors that mean
 * something (a contact's ring, green go, red danger) keep their own color instead.
 */
@Composable
fun neonOutline(width: Dp = 2.dp): BorderStroke = BorderStroke(
    width,
    Brush.linearGradient(
        if (blackIce()) NewtIceColors.calm else listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary),
    ),
)

/**
 * The outline for the one thing a screen is about: the caller, the next event, the next
 * turn. In Black ICE it's the desktop's full neon border, a little thicker, so it stands
 * out from the calm [neonOutline] on everything else; use it once a screen. In Tokyo Night
 * it's the same as [neonOutline].
 */
@Composable
fun litOutline(width: Dp = 2.dp): BorderStroke =
    if (blackIce()) BorderStroke(width + 0.5.dp, Brush.linearGradient(NewtIceColors.lit)) else neonOutline(width)

/** Text fields outlined to match: purple at rest, blue while typing (Black ICE: steel, then cyan). */
@Composable
fun neonFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    unfocusedBorderColor = if (blackIce()) NewtIceColors.calm.first() else MaterialTheme.colorScheme.secondary,
    focusedBorderColor = MaterialTheme.colorScheme.primary,
)

/** Title of a main tab, with the Settings gear in the top-right corner. */
@Composable
fun TabHeader(title: String, onOpenSettings: () -> Unit) {
    NewtPromptLine(LocalNewtHost.current, NewtLook.command(title), title = null)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .weight(1f)
                .semantics { heading() },
        )
        IconButton(onClick = onOpenSettings, modifier = Modifier.size(56.dp)) {
            Icon(Icons.Filled.Settings, contentDescription = "Settings", modifier = Modifier.size(32.dp))
        }
    }
}

/** Hollow star for "not a favorite" (the filled star means it is). Material's star_border path. */
val StarOutline: ImageVector by lazy {
    ImageVector.Builder(
        name = "StarOutline",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).addPath(
        pathData = addPathNodes(
            "M22,9.24l-7.19,-0.62L12,2 9.19,8.63 2,9.24l5.46,4.73L5.82,21 12,17.27 18.18,21l-1.63,-7.03L22,9.24z" +
                "M12,15.4l-3.76,2.27 1,-4.28 -3.32,-2.88 4.38,-0.38L12,6.1l1.71,4.04 4.38,0.38 -3.32,2.88 1,4.28L12,15.4z",
        ),
        fill = SolidColor(Color.Black),
    ).build()
}
