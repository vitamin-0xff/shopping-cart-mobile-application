package com.example.myapplication.backend.models

data class ErrorDetail(
    val code: String,
    val message: String,
    val details: Any? = null
)
data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val error: ErrorDetail?,
    val timestamp: String,
    val status: Int,
    val path: String
)