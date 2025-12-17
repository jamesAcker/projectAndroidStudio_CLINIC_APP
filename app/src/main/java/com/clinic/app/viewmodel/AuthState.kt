package com.clinic.app.viewmodel

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class LoginSuccess(val userId: Int) : AuthState()
    object RegisterSuccess : AuthState()
    data class Error(val message: String) : AuthState()
}