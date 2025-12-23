package com.example.myapplication.viewmodels

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.backend.client.APICallsSingleton
import com.example.myapplication.backend.models.Product
import com.example.myapplication.backend.models.ScreenStatus
import com.example.myapplication.backend.models.ShoppingItemCreate
import com.example.myapplication.backend.models.ShoppingItemResponse
import com.example.myapplication.backend.models.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ShoppingViewModel: ViewModel() {
    val listOfShoppingItems = mutableStateListOf<ShoppingItemResponse>()
    private val _currentRequestShown: Channel<UiEvent> = Channel(Channel.BUFFERED)
    val currentRequestShown = _currentRequestShown.receiveAsFlow()
    val currentSelectedProduct = mutableStateOf<Product?>(null)
    val currentSelectedShoppingItem = mutableStateOf<ShoppingItemResponse?>(null)
    val screenStatus = mutableStateOf<ScreenStatus?>(null)

    /**
     * status of payment
     */
    val isPaid = mutableStateOf(false)
    val areWePaying = mutableStateOf(false)

    private val _clientSecret = MutableStateFlow<String?>(null)
    val clientSecret = _clientSecret.asStateFlow()

    /**
     * Load shopping items of current shopping id
     */
    fun loadShoppingItems(shoppingId: String) {
        viewModelScope.launch {
            screenStatus.value = ScreenStatus.Loading
            val response = APICallsSingleton.getShoppingItemsOfShopping(shoppingId)
            if(response.success && response.data?.content != null) {
                listOfShoppingItems.clear()
                listOfShoppingItems.addAll(response.data.content)
                screenStatus.value = null
            }else if(!response.success && response.error != null) {
                screenStatus.value = ScreenStatus.Error(response.error.message)
            }else {
                screenStatus.value = ScreenStatus.Error("Unexpected error occur")
            }
        }
    }

    /**
     * Create a shopping item
     */
    fun createShoppingItem(shoppingId: String, productId: String, quantity: Int) {
        viewModelScope.launch {
            screenStatus.value = ScreenStatus.Loading
            val response = APICallsSingleton.createShoppingItem(ShoppingItemCreate(shoppingId, productId, quantity))
            if(response.success && response.data != null) {
                listOfShoppingItems.add(0, response.data)
                screenStatus.value = null
            }else if(!response.success && response.error != null) {
                screenStatus.value = ScreenStatus.Error(response.error.message)
            }else {
                screenStatus.value = ScreenStatus.Error("Unexpected error occur")
            }
        }
    }

    /**
     * Delete a shopping item
     */
    fun deleteProductFromShopping(shoppingId: String, productId: String) {
        viewModelScope.launch {
            screenStatus.value = ScreenStatus.Loading
            /**
             * sync
             */
            APICallsSingleton.deleteProductFromShopping(shoppingId, productId)
            listOfShoppingItems.removeIf { "${it.shoppingId}:${it.shoppingId}" == "${shoppingId}:${shoppingId}" }
            screenStatus.value = null
        }
    }

    fun markAsPaid(shoppingId: String) {
        viewModelScope.launch {
            screenStatus.value = ScreenStatus.Loading
            /**
             * sync
             */
            val response = APICallsSingleton.markAsPaid(shoppingId)

            if(response.success && response.data != null) {
                isPaid.value = true
                screenStatus.value = null
            }else if(!response.success && response.error != null) {
                screenStatus.value = ScreenStatus.Error(response.error.message)
            }else {
                screenStatus.value = ScreenStatus.Error("Unexpected error occur")
            }
            println("Status of screen ${areWePaying}, $isPaid" )
        }

    }

    fun submitError(message: String) {
        screenStatus.value = ScreenStatus.Error(message)
    }

    fun getProductsByBarCode(barcode: String) {
        viewModelScope.launch {
            screenStatus.value = ScreenStatus.Loading
            val response = APICallsSingleton.getProductByBarcode(barcode)
            if(response.success && response.data != null) {
                currentSelectedProduct.value = response.data
                screenStatus.value = null
            }else if(response.error != null) {
                screenStatus.value = ScreenStatus.Error(response.error.message)
            }else {
                screenStatus.value = ScreenStatus.Error("Unexpected Error just happened")
            }

        }
    }



    fun createPayment(shoppingId: String, cartId: String) {
        screenStatus.value = ScreenStatus.Loading
        areWePaying.value = true
        viewModelScope.launch {
            val response = APICallsSingleton.createIntent(
                shoppingId,
            )
            _clientSecret.value = response.data?.clientSecret
            areWePaying.value = false
            screenStatus.value = null
        }

    }

    fun restScreenStatus() {
        screenStatus.value = null
    }

    fun clearProductInfo() {
        currentSelectedProduct.value = null
    }
    fun requestDemo() {
//        currentSelectedProduct.value = dummyShoppingItems[kotlin.random.Random.nextInt(3)].product
    }
    fun clickedItemFindByKey(stringKey: String) {
            val selectedValue = listOfShoppingItems.find { "${it.shoppingId}:${it.productId}" == stringKey }
        currentSelectedShoppingItem.value = selectedValue
    }
    fun clearShoppingItem() {
        currentSelectedShoppingItem.value = null
    }
    fun requestDataInfo(code: String) {
    }

    fun addToItems() {

    }
}