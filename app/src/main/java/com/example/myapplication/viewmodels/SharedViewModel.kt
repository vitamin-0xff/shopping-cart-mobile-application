package com.example.myapplication.viewmodels

import android.os.Build
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.GlobalConfig
import com.example.myapplication.backend.client.APICallsSingleton
import com.example.myapplication.backend.models.Shopping
import com.example.myapplication.backend.models.ShoppingCreate
import com.example.myapplication.backend.models.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.util.Date
import java.util.UUID

class SharedViewModel: ViewModel() {
    val shoppingData: MutableState<Shopping?> = mutableStateOf(null)
    val username: MutableState<String?> = mutableStateOf(null)
    val isLoading = mutableStateOf(false)
    val error: MutableState<String?> = mutableStateOf(null)

    private val _events = Channel<UiEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()


    fun createShopping() {
        viewModelScope.launch {
            isLoading.value = true
            val clientName = when  {
                (username.value?.length ?: 0) > 4 -> username.value!!
                else -> UUID.randomUUID().toString()
            }
            val currentDate = when {
                (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) -> LocalDateTime.now().toString()
                else -> {
                    val formatter = SimpleDateFormat.getDateInstance().format("uuuu-MM-dd'T'HH:mm:ss")
                    val formattedDate = formatter.format( Date())
                    formattedDate
                }
            }
            val whatWeGot = APICallsSingleton.createShopping(
                    ShoppingCreate(cartId = GlobalConfig.CART_ID, clientName = clientName, shoppingDate = currentDate )
            )

            if(whatWeGot.success && whatWeGot.data != null) {
                shoppingData.value = whatWeGot.data
                _events.send(UiEvent.NavigateToHome)
            }else if (!whatWeGot.success && whatWeGot.error != null) {
                error.value = whatWeGot.error.message
            }
            isLoading.value = false
            username.value = null
        }
    }

}