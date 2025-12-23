package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun ThemedText(
    text: String,
    style: TextStyle = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
    colorType: TextColor = TextColor.Primary,
    modifier: Modifier = Modifier,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    val color = when (colorType) {
        TextColor.Primary -> MaterialTheme.colorScheme.onSurface
        TextColor.Secondary -> MaterialTheme.colorScheme.onSurfaceVariant
        TextColor.Muted -> MaterialTheme.colorScheme.outline
        TextColor.Disabled -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }

    Text(
        text = text,
        style = style,
        color = color,
        modifier = modifier,
        maxLines = maxLines,
        overflow = overflow
    )
}

enum class TextColor {
    Primary,
    Secondary,
    Muted,
    Disabled
}
