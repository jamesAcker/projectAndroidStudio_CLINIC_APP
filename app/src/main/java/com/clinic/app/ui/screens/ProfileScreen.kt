package com.clinic.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clinic.app.data.entity.User
import com.clinic.app.ui.components.CustomButton
import com.clinic.app.viewmodel.AuthViewModel

@Composable
fun ProfileScreen(
    user: User?,
    authViewModel: AuthViewModel,
    onNavigateBack: () -> Unit,
    onEditProfile: () -> Unit = {}
) {
    var isEditing by remember { mutableStateOf(false) }
    var fullName by remember { mutableStateOf(user?.fullName ?: "") }
    var email by remember { mutableStateOf(user?.email ?: "") }
    var phone by remember { mutableStateOf(user?.phone ?: "") }
    var dateOfBirth by remember { mutableStateOf(user?.dateOfBirth ?: "") }
    var insuranceNumber by remember { mutableStateOf(user?.insuranceNumber ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = "Мой профиль",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }

        if (user != null) {
            if (!isEditing) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                            .align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.fullName.first().toString(),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    ProfileInfoCard(
                        title = "Полное имя",
                        value = user.fullName
                    )

                    ProfileInfoCard(
                        title = "Email",
                        value = user.email
                    )

                    ProfileInfoCard(
                        title = "Телефон",
                        value = user.phone
                    )

                    ProfileInfoCard(
                        title = "Дата рождения",
                        value = user.dateOfBirth
                    )

                    ProfileInfoCard(
                        title = "Номер полиса",
                        value = user.insuranceNumber
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    CustomButton(
                        text = "Редактировать профиль",
                        onClick = { isEditing = true },
                        isPrimary = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    Text("Редактирование профиля", fontSize = 18.sp, fontWeight = FontWeight.Bold)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Input fields
                    EditProfileField(
                        label = "Полное имя",
                        value = fullName,
                        onValueChange = { fullName = it }
                    )

                    EditProfileField(
                        label = "Email",
                        value = email,
                        onValueChange = { email = it }
                    )

                    EditProfileField(
                        label = "Телефон",
                        value = phone,
                        onValueChange = { phone = it }
                    )

                    EditProfileField(
                        label = "Дата рождения",
                        value = dateOfBirth,
                        onValueChange = { dateOfBirth = it }
                    )

                    EditProfileField(
                        label = "Номер полиса",
                        value = insuranceNumber,
                        onValueChange = { insuranceNumber = it }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Save Button
                    CustomButton(
                        text = "Сохранить изменения",
                        onClick = {
                            // ✅ ВЫЗЫВАЕМ ФУНКЦИЮ ИЗ VIEW MODEL
                            authViewModel.updateProfile(
                                fullName = fullName,
                                email = email,
                                phone = phone,
                                dateOfBirth = dateOfBirth,
                                insuranceNumber = insuranceNumber
                            )
                            isEditing = false
                        },
                        isPrimary = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    CustomButton(
                        text = "Отмена",
                        onClick = {
                            isEditing = false
                        },
                        isPrimary = false,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        CustomButton(
            text = "Назад",
            onClick = onNavigateBack,
            isPrimary = false,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Composable
fun EditProfileField(label: String, value: String, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp)
        )
    }
}

@Composable
fun ProfileInfoCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = value,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}