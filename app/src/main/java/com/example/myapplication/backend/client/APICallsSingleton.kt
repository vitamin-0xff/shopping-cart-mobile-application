package com.example.myapplication.backend.client

import com.example.myapplication.backend.models.ApiResponse
import com.example.myapplication.backend.models.ClientSecretResponse
import com.example.myapplication.backend.models.Page
import com.example.myapplication.backend.models.Product
import com.example.myapplication.backend.models.Shopping
import com.example.myapplication.backend.models.ShoppingCreate
import com.example.myapplication.backend.models.ShoppingItemCreate
import com.example.myapplication.backend.models.ShoppingItemResponse
import retrofit2.http.Path

object APICallsSingleton {
    suspend fun createShopping(shoppingCreate: ShoppingCreate): ApiResponse<Shopping> = ApiClient.service.createShopping(shoppingCreate)
    suspend fun getProductById(id: String): ApiResponse<Product> = ApiClient.service.productById(id)
    suspend fun getProductByBarcode(barcode: String): ApiResponse<Product> = ApiClient.service.productByBarcode(barcode)
    suspend fun getShoppingItemsOfShopping(shoppingId: String): ApiResponse<Page<ShoppingItemResponse>> =
        ApiClient.service.getShoppingItemsOfShopping(shoppingId)
    suspend fun createShoppingItem(shoppingItemCreate: ShoppingItemCreate): ApiResponse<ShoppingItemResponse> =
        ApiClient.service.createShoppingItem(shoppingItemCreate)
    suspend fun deleteProductFromShopping(shoppingId: String, productId: String): Unit =
        ApiClient.service.deleteProductFromShopping(shoppingId, productId)

    suspend fun createIntent(
        shoppingId: String,
    ): ApiResponse<ClientSecretResponse> = ApiClient.service.createIntent(shoppingId)

    suspend fun markAsPaid(
        @Path("id") id: String,
    ): ApiResponse<Shopping> = ApiClient.service.markAsPaid(id)

}