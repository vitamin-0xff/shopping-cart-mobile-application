package com.example.myapplication.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.GlobalConfig
import com.example.myapplication.R
import com.example.myapplication.backend.models.Product
import com.example.myapplication.ui.theme.*
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ProductInfoDialog(
    product: Product,
    onDismiss: () -> Unit,
    onConfirmPayment: (String, Int) -> Unit // Separate callback for payment action
) {
    var qteOfSelectedProduct by remember { mutableIntStateOf(1) }

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(16.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Product Image
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface)
                ) {
                    if (product.imageUri.isNotEmpty()) {
                        AsyncImage(
                            model = "${GlobalConfig.MINIO_URI}wearing-clothes-woman-store-v2/${product.imageUri}",
                            contentDescription = product.label,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Image(
                            painter = painterResource(id = R.drawable.ic_launcher_background),
                            contentDescription = "Product placeholder",
                            modifier = Modifier
                                .size(100.dp)
                                .align(Alignment.Center)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Product Title
                ThemedText(
                    text = product.label,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    colorType = TextColor.Primary
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Price Summary Banner
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ThemedText(
                            text = "Total Price",
                            style = MaterialTheme.typography.titleMedium,
                            colorType = TextColor.Primary
                        )

                        val formattedFinalPrice = formatCurrency(product.finalPrice)
                        val discount = product.discountPercentage
//
//                        if (discount > 0) {
//                            // Show discounted price with original price strikethrough
//                            Text(
//                                text = buildAnnotatedString {
//                                    withStyle(
//                                        SpanStyle(
//                                            color = MaterialTheme.colorScheme.error,
//                                            fontWeight = FontWeight.Bold
//                                        )
//                                    ) {
//                                        append(formattedFinalPrice)
//                                    }
//                                    append(" ")
//                                    withStyle(
//                                        SpanStyle(
//                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
//                                        )
//                                    ) {
//                                        append(formatCurrency(product.price))
//                                    }
//                                    append(" (-${String.format("%.0f", discount)}%)")
//                                }.toString(),
//                                style = MaterialTheme.typography.titleLarge,
//                                colorType = TextColor.Primary
//                            )
//                        } else {
//                            ThemedText(
//                                text = formattedFinalPrice,
//                                style = MaterialTheme.typography.titleLarge.copy(
//                                    fontWeight = FontWeight.Bold
//                                ),
//                                colorType = TextColor.Primary
//                            )
//                        }
                    }
                }

                // Details Section
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    InfoRow("Description", product.description, maxLines = 3)
                    InfoRow("Category", product.type)
                    InfoRow("Stock", "${product.stockQuantity} units")
                    InfoRow("Barcode", product.barcode)

                    // Active status with color indicator
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ThemedText(
                            text = "Qte",
                            style = MaterialTheme.typography.bodyMedium,
                            colorType = TextColor.Muted
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                          OutlinedTextField(value = if(qteOfSelectedProduct == 0) "" else qteOfSelectedProduct.toString(), onValueChange = {value -> qteOfSelectedProduct = if(value.matches("\\d+".toRegex())) value.toInt() else 0}, keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number), modifier = Modifier.width(48.dp), colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White), singleLine = true)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onConfirmPayment(product.id, qteOfSelectedProduct) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                ThemedText(
                    text = "Confirm & Pay (${formatCurrency(product.finalPrice * (if(qteOfSelectedProduct > 0 ) qteOfSelectedProduct else 1))})",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    colorType = TextColor.Primary
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.height(56.dp)
            ) {
                ThemedText(
                    text = "Cancel",
                    style = MaterialTheme.typography.labelLarge,
                    colorType = TextColor.Muted
                )
            }
        }
    )
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
    maxLines: Int = 1
) {
    Column {
        ThemedText(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            colorType = TextColor.Muted
        )

        ThemedText(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            colorType = TextColor.Primary,
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// Helper functions
private fun formatCurrency(amount: Double): String {
    val format = NumberFormat.getCurrencyInstance(Locale.getDefault())
    return format.format(amount)
}

private fun formatDate_(isoDate: String): String {
    return try {
        // Simple date formatting - adjust based on your date format
        isoDate.split("T")[0] // Show just YYYY-MM-DD
    } catch (e: Exception) {
        isoDate // Fallback to original if parsing fails
    }
}