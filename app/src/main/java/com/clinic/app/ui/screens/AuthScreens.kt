package com.clinic.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clinic.app.data.entity.User
import com.clinic.app.ui.components.CustomButton
import com.clinic.app.ui.components.CustomTextField
import com.clinic.app.viewmodel.AuthViewModel
import com.clinic.app.viewmodel.AuthViewModel.AuthState


@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    onLoginSuccess: (Int) -> Unit,
    onNavigateToRegister: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }
    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        when (authState) {
            is AuthState.LoginSuccess -> {
                onLoginSuccess((authState as AuthState.LoginSuccess).userId)
            }
            is AuthState.Error -> {
                emailError = (authState as AuthState.Error).message
            }
            else -> {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🏥 Поликлиника",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Вход в систему",
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            errorMessage = emailError
        )

        Spacer(modifier = Modifier.height(16.dp))

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Пароль",
            isPassword = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        CustomButton(
            text = "Войти",
            onClick = {
                if (email.isBlank()) {
                    emailError = "Email не может быть пустым"
                } else {
                    authViewModel.login(email, password)
                }
            },
            isLoading = authState is AuthState.Loading
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Нет аккаунта? ",
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Зарегистрироваться",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable { onNavigateToRegister() }
            )
        }
    }
}

@Composable
fun RegisterScreen(
    authViewModel: AuthViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var dateOfBirth by remember { mutableStateOf("") }
    var insuranceNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.RegisterSuccess) {
            onRegisterSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Регистрация",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        CustomTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = "Полное имя"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
            errorMessage = if (authState is AuthState.Error) (authState as AuthState.Error).message else null
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = phone,
            onValueChange = { phone = it },
            label = "Телефон"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = dateOfBirth,
            onValueChange = { dateOfBirth = it },
            label = "Дата рождения (ДД.ММ.ГГГГ)"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = insuranceNumber,
            onValueChange = { insuranceNumber = it },
            label = "Номер полиса"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = password,
            onValueChange = { password = it },
            label = "Пароль",
            isPassword = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = "Подтвердить пароль",
            isPassword = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        CustomButton(
            text = "Зарегистрироваться",
            onClick = {
                authViewModel.register(
                    fullName, email, phone, dateOfBirth,
                    insuranceNumber, password, confirmPassword
                )
            },
            isLoading = authState is AuthState.Loading
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Уже есть аккаунт? Войти",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .clickable { onNavigateToLogin() }
        )
    }
}

@Composable
fun EditProfileScreen(
    user: User,
    authViewModel: AuthViewModel,
    onSaveSuccess: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var fullName by remember { mutableStateOf(user.fullName) }
    var phone by remember { mutableStateOf(user.phone) }
    var dateOfBirth by remember { mutableStateOf(user.dateOfBirth) }
    var insuranceNumber by remember { mutableStateOf(user.insuranceNumber) }
    var email by remember { mutableStateOf(user.email) }

    val authState by authViewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.ProfileUpdateSuccess) {
            onSaveSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = "Редактирование профиля",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        CustomTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = "Полное имя"
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email",
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = phone,
            onValueChange = { phone = it },
            label = "Телефон"
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = dateOfBirth,
            onValueChange = { dateOfBirth = it },
            label = "Дата рождения (ДД.ММ.ГГГГ)"
        )
        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = insuranceNumber,
            onValueChange = { insuranceNumber = it },
            label = "Номер полиса"
        )
        Spacer(modifier = Modifier.height(24.dp))

        CustomButton(
            text = "Сохранить изменения",
            onClick = {
                val updatedUser = user.copy(
                    fullName = fullName,
                    phone = phone,
                    dateOfBirth = dateOfBirth,
                    insuranceNumber = insuranceNumber
                )
                authViewModel.updateProfile(
                    fullName = fullName,
                    email = email,
                    phone = phone,
                    dateOfBirth = dateOfBirth,
                    insuranceNumber = insuranceNumber
                )
            },
            isPrimary = true,
            modifier = Modifier.fillMaxWidth(),
            isLoading = authState is AuthState.Loading
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomButton(
            text = "Отмена",
            onClick = onNavigateBack,
            isPrimary = false,
            modifier = Modifier.fillMaxWidth()
        )
    }
}