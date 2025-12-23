package com.example.myapplication.screens

import android.app.Activity
import android.provider.CalendarContract
import android.text.Layout
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.backend.models.UiEvent
import com.example.myapplication.ui.theme.ContainerColor
import com.example.myapplication.ui.theme.TextColor
import com.example.myapplication.ui.theme.ThemedCard
import com.example.myapplication.ui.theme.ThemedText
import com.example.myapplication.viewmodels.SharedViewModel

@Composable
fun WelcomeScreen(viewModel: SharedViewModel, modifier: Modifier = Modifier, toShopScreen: () -> Unit
) {
    val context = LocalContext.current as Activity

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when(event) {
                is UiEvent.NavigateToHome -> {
                    toShopScreen()
                }
                is UiEvent.ShowError -> {
                    Toast.makeText(context, "Error has Occur " + event.message, Toast.LENGTH_LONG)
                }
                else -> {
                    println("There is a fucking issue")
                }
            }
        }
    }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            ThemedCard(containerColorType = ContainerColor.Surface) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.heightIn(400.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.CenterVertically)
                    ) {
                        Column {
                            ThemedText(
                                text = "Jump in",
                                style = MaterialTheme.typography.displayMedium,
                                colorType = TextColor.Primary
                            )
                            // Muted subtext
                            ThemedText(
                                text = "Have a nice shopping journey with us",
                                style = MaterialTheme.typography.labelMedium,
                                colorType = TextColor.Muted
                            )
                        }
                        // Title
                        OutlinedTextField(
                            value = viewModel.username.value ?: "",
                            onValueChange = { viewModel.username.value = it },
                            label = {
                                ThemedText(
                                    text = "First Name (Optional)",
                                    colorType = TextColor.Secondary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                cursorColor = MaterialTheme.colorScheme.primary
                            ),

                            )
                        Button({
                            viewModel.createShopping()
                               },
                            enabled = !viewModel.isLoading.value,
                            shape = RoundedCornerShape(4.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp, alignment = Alignment.CenterHorizontally),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (viewModel.isLoading.value) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp))
                                }
                                ThemedText("Let's Get Into It", modifier = Modifier.padding(4.dp))
                            }
                        }
                    }

                    HorizontalDivider(color = Color.Gray)
                    Box( modifier = Modifier.heightIn(50.dp).fillMaxWidth(), contentAlignment = Alignment.Center ) {
                        ThemedText("Join US", colorType = TextColor.Muted)
                    }
                }
            }
        }

}

