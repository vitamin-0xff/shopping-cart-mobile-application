package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.backend.models.ShoppingItemResponse
import com.example.myapplication.ui.theme.ContainerColor
import com.example.myapplication.ui.theme.TextColor
import com.example.myapplication.ui.theme.ThemedCard
import com.example.myapplication.ui.theme.ThemedText

@Composable
fun ShoppingItemsList(
    items: List<ShoppingItemResponse>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { shoppingItem ->
            ShoppingItemRow(shoppingItem)
        }
    }
}


@Composable
fun ShoppingItemRow(
    item: ShoppingItemResponse
) {
    ThemedCard(
        modifier = Modifier.fillMaxWidth(),
        containerColorType = ContainerColor.SurfaceVariant,
        elevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Product label
            ThemedText(
                text = item.productLabel,
                style = MaterialTheme.typography.titleSmall,
                colorType = TextColor.Primary
            )

            // Quantity + unit price
            ThemedText(
                text = "Qty: ${item.quantity} • Unit: ${item.unitPrice}",
                style = MaterialTheme.typography.bodySmall,
                colorType = TextColor.Secondary
            )

            // Discount (only if applied)
            if (item.discountApplied > 0) {
                ThemedText(
                    text = "Discount: -${item.discountApplied}",
                    style = MaterialTheme.typography.bodySmall,
                    colorType = TextColor.Muted
                )
            }
            // Total price
            ThemedText(
                text = "Total: ${item.totalPrice}",
                style = MaterialTheme.typography.bodyMedium,
                colorType = TextColor.Primary
            )
        }
    }
}
