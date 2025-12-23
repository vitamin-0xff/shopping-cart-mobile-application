package com.example.myapplication.backend.models

sealed class UiEvent {
    object NavigateToHome : UiEvent()
    data class ShowError(val message: String) : UiEvent()
}