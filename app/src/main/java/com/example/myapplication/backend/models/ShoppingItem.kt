package com.example.myapplication.backend.models

data class ShoppingItemResponse(
    val shoppingId: String,
    val productId: String,
    val productLabel: String,
    val quantity: Int,
    val unitPrice: Double,
    val discountApplied: Double,
    val totalPrice: Double,
    val product: Product,
    val createdAt: String,
    val updatedAt: String
)

data class ShoppingItemCreate(
    val shoppingId: String,
    val productId: String,
    val quantity: Int
)