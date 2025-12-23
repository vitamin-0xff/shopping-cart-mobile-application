package com.example.myapplication.backend.client

import com.example.myapplication.GlobalConfig
import com.example.myapplication.backend.models.ApiResponse
import com.example.myapplication.backend.models.ClientSecretResponse
import com.example.myapplication.backend.models.Page
import com.example.myapplication.backend.models.Product
import com.example.myapplication.backend.models.Shopping
import com.example.myapplication.backend.models.ShoppingCreate
import com.example.myapplication.backend.models.ShoppingItemCreate
import com.example.myapplication.backend.models.ShoppingItemResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

// Retrofit setup
interface ApiService {
    @GET("products/{id}")
    suspend fun productById(@Path("id") id: String): ApiResponse<Product>

    @GET("products/barcode/{barcode}")
    suspend fun productByBarcode(@Path("barcode") barcode: String): ApiResponse<Product>

    @POST("shopping")
    suspend fun createShopping(@Body shoppingCreate: ShoppingCreate): ApiResponse<Shopping>

    @GET("shopping-items/shopping/{shoppingId}")
    suspend fun getShoppingItemsOfShopping(@Path("shoppingId") shoppingId: String): ApiResponse<Page<ShoppingItemResponse>>

    @POST("shopping-items")
    suspend fun createShoppingItem(@Body shoppingItemCreate: ShoppingItemCreate): ApiResponse<ShoppingItemResponse>

    @DELETE("shopping-items/shopping/{shoppingId}/product/{productId}")
    suspend fun deleteProductFromShopping(@Path("shoppingId") shoppingId: String, @Path("productId") productId: String)

    @GET("shopping/shopping/create-intent/{shoppingId}")
    suspend fun createIntent(
         @Path("shoppingId") shoppingId: String,
    ): ApiResponse<ClientSecretResponse>



    @POST("shopping/{id}/pay")
    suspend fun markAsPaid(
        @Path("id") id: String,
    ): ApiResponse<Shopping>

}

object ApiClient {
    private val retrofit = Retrofit.Builder()
        .baseUrl(GlobalConfig.BASE_API)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: ApiService = retrofit.create(ApiService::class.java)
}


