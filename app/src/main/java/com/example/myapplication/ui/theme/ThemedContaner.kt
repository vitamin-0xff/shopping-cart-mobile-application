package com.example.myapplication.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ThemedCard(
    modifier: Modifier = Modifier,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(12.dp),
    elevation: Dp = 4.dp,
    containerColorType: ContainerColor = ContainerColor.Surface,
    content: @Composable ColumnScope.() -> Unit
) {
    val backgroundColor = when (containerColorType) {
        ContainerColor.Surface -> MaterialTheme.colorScheme.surface
        ContainerColor.SurfaceVariant -> MaterialTheme.colorScheme.surfaceVariant
        ContainerColor.Primary -> MaterialTheme.colorScheme.primary
        ContainerColor.Secondary -> MaterialTheme.colorScheme.secondary
    }

    Card(
        modifier = modifier,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Column(content = content)
    }
}

enum class ContainerColor {
    Surface,
    SurfaceVariant,
    Primary,
    Secondary
}
