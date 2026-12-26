package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = CobaltPrimary,
    onPrimary = Color.White,
    primaryContainer = CobaltSoft,
    onPrimaryContainer = CobaltDark,
    secondary = EmeraldSecondary,
    onSecondary = Color.White,
    secondaryContainer = EmeraldSoft,
    onSecondaryContainer = Color(0xFF064E3B),
    tertiary = MarigoldTertiary,
    onTertiary = Color.White,
    tertiaryContainer = MarigoldSoft,
    onTertiaryContainer = Color(0xFF5C3800),
    error = TerracottaAlert,
    onError = Color.White,
    errorContainer = TerracottaSoft,
    onErrorContainer = Color(0xFF6B1A0D),
    background = ParchmentBg,
    onBackground = InkNavy,
    surface = ParchmentSurface,
    onSurface = InkNavy,
    surfaceVariant = ParchmentVariant,
    onSurfaceVariant = MutedInk,
    outline = ParchmentOutline,
    outlineVariant = ParchmentOutlineSubtle,
)

private val DarkColorScheme = darkColorScheme(
    primary = CobaltBright,
    onPrimary = CobaltDark,
    primaryContainer = CobaltContainerDark,
    onPrimaryContainer = Color(0xFFDCE4FF),
    secondary = EmeraldBright,
    onSecondary = Color(0xFF043025),
    secondaryContainer = EmeraldContainerDark,
    onSecondaryContainer = Color(0xFFC2F5E5),
    tertiary = MarigoldBright,
    onTertiary = Color(0xFF3A2400),
    tertiaryContainer = MarigoldContainerDark,
    onTertiaryContainer = Color(0xFFFFE6B3),
    error = TerracottaBright,
    onError = Color(0xFF470D04),
    errorContainer = TerracottaContainerDark,
    onErrorContainer = Color(0xFFFFD8D0),
    background = BlueprintNight,
    onBackground = Color(0xFFF2F4F8),
    surface = DraftingSlate,
    onSurface = Color(0xFFF2F4F8),
    surfaceVariant = DraftingSlateHigh,
    onSurfaceVariant = MutedInkDark,
    outline = DarkOutline,
    outlineVariant = DarkOutlineSubtle,
)

val NakshaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun AiNakshaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = NakshaShapes,
        content = content,
    )
}
