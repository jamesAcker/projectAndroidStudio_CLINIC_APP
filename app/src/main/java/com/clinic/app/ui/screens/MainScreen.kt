package com.clinic.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clinic.app.ui.components.CustomButton
import com.clinic.app.viewmodel.AuthViewModel
import com.clinic.app.viewmodel.DoctorViewModel

@Composable
fun MainScreen(
    userId: Int,
    authViewModel: AuthViewModel,
    doctorViewModel: DoctorViewModel,
    onNavigateToAppointment: () -> Unit,
    onNavigateToAppointments: () -> Unit,
    onNavigateToDoctors: () -> Unit,
    onNavigateToClinics: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onLogout: () -> Unit

) {
    val currentUser by authViewModel.currentUser.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(0.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "🏥 Поликлиника",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = "Добро пожаловать, ${currentUser?.fullName ?: "Пациент"}",
                    fontSize = 18.sp,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )

                CustomButton(
                    text = "Мои приёмы 📋",
                    onClick = onNavigateToAppointments,
                    isPrimary = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Быстрые действия",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {
                MainActionCard(
                    icon = "📅",
                    title = "Запись на приём",
                    description = "Запишитесь к врачу на нужное время",
                    onClick = onNavigateToAppointment
                )
            }

            item {
                MainActionCard(
                    icon = "👨",
                    title = "Наши врачи",
                    description = "Посмотрите список врачей и их специальности",
                    onClick = onNavigateToDoctors
                )
            }

            item {
                MainActionCard(
                    icon = "🏪",
                    title = "Поликлиники",
                    description = "Найдите ближайшую к вам поликлинику",
                    onClick = onNavigateToClinics
                )
            }

            item {
                MainActionCard(
                    icon = "👤",
                    title = "Мой профиль",
                    description = "Управляйте своей информацией",
                    onClick = onNavigateToProfile
                )
            }
        }

        CustomButton(
            text = "Выход",
            onClick = {
                authViewModel.logout()
                onLogout()
            },
            isPrimary = false,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Composable
fun MainActionCard(
    icon: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icon,
                fontSize = 40.sp,
                modifier = Modifier.padding(end = 16.dp)
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}