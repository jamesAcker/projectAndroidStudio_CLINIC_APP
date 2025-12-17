package com.clinic.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clinic.app.data.entity.User
import com.clinic.app.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    fun register(
        fullName: String,
        email: String,
        phone: String,
        dateOfBirth: String,
        insuranceNumber: String,
        password: String,
        confirmPassword: String
    ) {
        if (password != confirmPassword) {
            _authState.value = AuthState.Error("Пароли не совпадают")
            return
        }

        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading

                if (userRepository.checkEmailExists(email)) {
                    _authState.value = AuthState.Error("Email уже зарегистрирован")
                    return@launch
                }

                val user = User(
                    fullName = fullName,
                    email = email,
                    phone = phone,
                    dateOfBirth = dateOfBirth,
                    insuranceNumber = insuranceNumber,
                    password = password
                )

                userRepository.registerUser(user)
                _authState.value = AuthState.RegisterSuccess
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Ошибка регистрации")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading

                val user = userRepository.loginUser(email, password)
                if (user != null) {
                    _currentUser.value = user
                    _authState.value = AuthState.LoginSuccess(user.userId)
                } else {
                    _authState.value = AuthState.Error("Неверные учетные данные")
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Ошибка входа")
            }
        }
    }

    fun updateProfile(
        fullName: String,
        email: String,
        phone: String,
        dateOfBirth: String,
        insuranceNumber: String
    ) {
        viewModelScope.launch {
            try {
                _authState.value = AuthState.Loading

                val updatedUser = _currentUser.value?.copy(
                    fullName = fullName,
                    email = email,
                    phone = phone,
                    dateOfBirth = dateOfBirth,
                    insuranceNumber = insuranceNumber
                )

                if (updatedUser != null) {
                    userRepository.updateUser(updatedUser)
                    _currentUser.value = updatedUser
                    _authState.value = AuthState.ProfileUpdateSuccess
                }
            } catch (e: Exception) {
                _authState.value = AuthState.Error(e.message ?: "Ошибка обновления профиля")
            }
        }
    }

    fun logout() {
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }

    sealed class AuthState {
        object Idle : AuthState()
        object Loading : AuthState()
        data class LoginSuccess(val userId: Int) : AuthState()
        object RegisterSuccess : AuthState()
        object ProfileUpdateSuccess : AuthState()
        data class Error(val message: String) : AuthState()
    }
}