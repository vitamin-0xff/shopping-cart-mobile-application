package com.example.myapplication.backend.models

/**
 *  1. take barcode send it to server => request | viewModel => ui (events)
 *  2. ui to viewModel (callbacks)
 */


sealed class ShoppingEvents {
    data class RequestProductInfo(
        val product: Product
    ) : UiEvent()
}