package com.example.myapplication.backend.models

sealed class ScreenStatus {
    object Loading: ScreenStatus()
    class Error(
        val error: String
    ): ScreenStatus()
}