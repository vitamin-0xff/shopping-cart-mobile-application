package com.example.myapplication.backend.models

data class ShoppingCreate(
    val cartId: String,
    val shoppingDate: String,
    val clientName: String,
    val totalAmount: Double = 0.0
)


data class Shopping(
    val id: String,
    val cartId: String,
    val shoppingDate: String,
    val status: String,
    val clientName: String,
    val totalAmount: Double,
    val createdAt: String,
    val updatedAt: String
)

