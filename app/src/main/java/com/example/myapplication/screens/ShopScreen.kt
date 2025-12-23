package com.example.myapplication.screens


import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.myapplication.backend.models.ScreenStatus
import com.example.myapplication.ui.components.BarcodeScannerModal
import com.example.myapplication.ui.components.CameraPermissionGate
import com.example.myapplication.ui.components.CancelShoppingItemAlert
import com.example.myapplication.ui.components.ProductInfoDialog
import com.example.myapplication.ui.components.ShoppingDashboardHeader
import com.example.myapplication.ui.components.ShoppingItemsListV2
import com.example.myapplication.ui.theme.TextColor
import com.example.myapplication.ui.theme.ThemedCard
import com.example.myapplication.ui.theme.ThemedText
import com.example.myapplication.viewmodels.SharedViewModel
import com.example.myapplication.viewmodels.ShoppingViewModel
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult
import com.stripe.android.paymentsheet.rememberPaymentSheet

@Composable
fun ShopScreen(
    viewModel: SharedViewModel,
    shoppingViewModel: ShoppingViewModel,
    modifier: Modifier = Modifier,
    toWelcomeScree: () -> Unit
) {
    LaunchedEffect(Unit) {
        shoppingViewModel.loadShoppingItems(viewModel.shoppingData.value?.id!!)
    }

    var isShownScanner by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val activity = context as ComponentActivity

    val clientSecret by shoppingViewModel.clientSecret.collectAsState()


    val paymentSheet = rememberPaymentSheet { result ->
        when (result) {
            is PaymentSheetResult.Completed -> {
                shoppingViewModel.markAsPaid(viewModel.shoppingData.value!!.id)
                Toast.makeText(activity, "Thank You for Shopping with us, have a nice day", Toast.LENGTH_LONG).show()
            }
            is PaymentSheetResult.Canceled -> {
                shoppingViewModel.submitError("Payment Cancelled")
            }
            is PaymentSheetResult.Failed -> {
                shoppingViewModel.submitError("Payment Failed")
            }
        }
    }

    LaunchedEffect(clientSecret) {
        clientSecret?.let {
            paymentSheet.presentWithPaymentIntent(
                it,
                PaymentSheet.Configuration(
                    merchantDisplayName = "Go Store"
                )
            )
        }
    }

    shoppingViewModel.screenStatus.value?.let {
        when(it) {
            is ScreenStatus.Loading -> {
                Box(modifier = Modifier.fillMaxSize().zIndex(999f).background(Color.Black.copy(alpha = 0.8f)), contentAlignment = Alignment.Center){
                    CircularProgressIndicator()
                }
            }
            is ScreenStatus.Error -> {
                AlertDialog(onDismissRequest = {
                    shoppingViewModel.restScreenStatus()
                },
                    title = {
                        ThemedText(
                            "Error"
                        )
                    },
                    confirmButton = {
                        TextButton({shoppingViewModel.restScreenStatus()}) {
                            Text("OK")
                        } },
                    text = {
                        ThemedText(it.error, colorType = TextColor.Muted)
                    }
                )
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            if(!shoppingViewModel.isPaid.value) {
                FloatingActionButton( {
                    isShownScanner = true
                },
                ) {
                    ThemedText("Scan")
                }
            }else {
                FloatingActionButton( {
                    toWelcomeScree()
                },
                ) {
                    ThemedText("Logout", modifier = Modifier.padding(horizontal = 4.dp))
                }
            }

        }
    ) { it ->

        Box(
            Modifier.padding(it)
        ){}
        shoppingViewModel.currentSelectedProduct.value?.let {
            ProductInfoDialog(
                it,
                onDismiss = {
                    shoppingViewModel.clearProductInfo()
                }
            ) { productId, quantity ->
                shoppingViewModel.createShoppingItem(productId = productId, shoppingId =  viewModel.shoppingData.value?.id!!,
                    quantity = quantity
                )
                shoppingViewModel.clearProductInfo()
            }
        }
        shoppingViewModel.currentSelectedShoppingItem.value?.let {
            CancelShoppingItemAlert(it, {
                shoppingViewModel.deleteProductFromShopping(it.shoppingId, it.productId)
                shoppingViewModel.clearShoppingItem()
            }, {
                shoppingViewModel.clearShoppingItem()
            })
        }

        val totalValue by remember(shoppingViewModel.listOfShoppingItems) {
            derivedStateOf {
                shoppingViewModel.listOfShoppingItems.map {
                    Pair(
                        it.product.finalPrice * it.quantity,
                        it.product.price - it.product.finalPrice
                    )
                }.reduceOrNull { (totalPrice, totalDesc), (priceA, descA) ->
                    Pair(
                        totalPrice + priceA,
                        totalDesc + descA
                    )
                }
            }
        }

        ThemedCard(Modifier.fillMaxSize()) {
            ShoppingDashboardHeader(
                onPayCardClick = {
                    if(shoppingViewModel.listOfShoppingItems.isNotEmpty()) {
                        shoppingViewModel.createPayment(viewModel.shoppingData.value?.id!!, viewModel.shoppingData.value?.cartId!!)
                    }else {
                        Toast.makeText(activity, "The Cart Is Empty", Toast.LENGTH_LONG).show()
                    }
                },
                shopping = viewModel.shoppingData.value!!,
                modifier = Modifier,
                totalPrice = totalValue?.first ?: 0.0,
                totalDiscount = totalValue?.second ?: 0.0,
                isPaid = shoppingViewModel.isPaid.value,
                areWepaying = shoppingViewModel.areWePaying.value
            )
            HorizontalDivider(Modifier.padding(vertical = 8.dp))
            ShoppingItemsListV2(
                shoppingViewModel.listOfShoppingItems,
                onItemClicked = { clickedItemKey ->
                    shoppingViewModel.clickedItemFindByKey(clickedItemKey)
                }
            )
        }

        if (isShownScanner) {
            CameraPermissionGate {
                BarcodeScannerModal({ isShownScanner = false }) { it ->
                    println("Code is here: $it")
                    isShownScanner = false
                    shoppingViewModel.getProductsByBarCode(it)
                }
            }

        }
    }
}