package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myapplication.GlobalConfig
import com.example.myapplication.backend.models.ShoppingItemResponse
import com.example.myapplication.ui.theme.ContainerColor
import com.example.myapplication.ui.theme.TextColor
import com.example.myapplication.ui.theme.ThemedCard
import com.example.myapplication.ui.theme.ThemedText
import java.text.NumberFormat
import java.util.*

// Helper for currency formatting
fun Double.toCurrency(): String {
    val format = NumberFormat.getCurrencyInstance(Locale.US)
    return format.format(this)
}

@Composable
fun ShoppingItemsListV2(
    items: List<ShoppingItemResponse>,
    onItemClicked: (index: String) -> Unit,
    modifier: Modifier = Modifier
) {
    if(items.isNotEmpty()) {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = items,
                key = { it.shoppingId + " " + it.productId } // Use key for better performance
            ) { shoppingItem ->
                ShoppingItemRowV2(shoppingItem, onItemClicked = onItemClicked)
            }
        }
    }else {
        ThemedCard(
            modifier = Modifier.fillMaxWidth().height(400.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ThemedText("No Shopping Item Until Now", colorType = TextColor.Muted)
            }
        }
    }

}

@Composable
fun ShoppingItemRowV2(
    item: ShoppingItemResponse,
    onItemClicked: (String) -> Unit
) {
    ThemedCard(
        modifier = Modifier.fillMaxWidth().clickable {
            onItemClicked("${item.shoppingId}:${item.productId}")
        },
        containerColorType = ContainerColor.SurfaceVariant,
        elevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .height(IntrinsicSize.Min), // Matches height of all children
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Product Image
            AsyncImage(
                model = "${GlobalConfig.MINIO_URI}wearing-clothes-woman-store-v2/${item.product.imageUri}",
                contentDescription = item.productLabel,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surface),
                contentScale = ContentScale.Crop
            )

            // 2. Product Details
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    ThemedText(
                        text = item.productLabel,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            lineHeight = 20.sp
                        ),
                        colorType = TextColor.Primary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    // Product Type Badge
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Text(
                            text = item.product.type.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                // Quantity Info
                ThemedText(
                    text = "Qty: ${item.quantity} × ${item.unitPrice.toCurrency()}",
                    style = MaterialTheme.typography.bodySmall,
                    colorType = TextColor.Secondary
                )
            }

            // 3. Price Info
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxHeight()
            ) {
                if (item.discountApplied > 0) {
                    // Original price with strikethrough
                    val originalTotal = item.totalPrice + item.discountApplied
                    Text(
                        text = originalTotal.toCurrency(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            textDecoration = TextDecoration.LineThrough
                        ),
                        color = MaterialTheme.colorScheme.error
                    )

                    ThemedText(
                        text = "-${item.discountApplied.toCurrency()}",
                        style = MaterialTheme.typography.labelSmall,
                        colorType = TextColor.Muted
                    )
                }

                ThemedText(
                    text = item.totalPrice.toCurrency(),
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold
                    ),
                    colorType = TextColor.Primary
                )
            }
        }
    }
}