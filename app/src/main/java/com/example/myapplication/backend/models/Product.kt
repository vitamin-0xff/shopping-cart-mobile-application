package com.example.myapplication.backend.models

data class Product(
    val id: String,
    val label: String,
    val description: String,
    val imageUri: String,
    val type: String,
    val price: Double,
    val stockQuantity: Int,
    val barcode: String,
    val discountPercentage: Double,
    val active: Boolean,
    val createdAt: String?,
    val updatedAt: String?,
    val finalPrice: Double
)
