package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.backend.models.Shopping
import com.example.myapplication.ui.theme.TextColor
import com.example.myapplication.ui.theme.ThemedText
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ShoppingHeader(
    shopping: Shopping,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().windowInsetsPadding(WindowInsets.systemBars).padding(vertical = 16.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Client name (title)
            ThemedText(
                text = shopping.clientName,
                style = MaterialTheme.typography.headlineMedium,
                colorType = TextColor.Primary
            )
            // Shopping date (muted)
            ThemedText(
                text = formatDate(shopping.shoppingDate).split("T")[0],
                style = MaterialTheme.typography.bodySmall,
                colorType = TextColor.Muted
            )
        }
    }
}

fun formatDate(date: String): String {
    return try {
        val input = SimpleDateFormat(
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            Locale.getDefault()
        )
        val output = SimpleDateFormat(
            "dd MMM yyyy • HH:mm",
            Locale.getDefault()
        )
        val parsed = input.parse(date)
        parsed?.let { output.format(it) } ?: date
    } catch (e: Exception) {
        date
    }
}

