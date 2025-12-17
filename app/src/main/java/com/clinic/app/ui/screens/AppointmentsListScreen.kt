package com.clinic.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.clinic.app.ui.components.AppointmentCard
import com.clinic.app.ui.components.CustomButton
import com.clinic.app.viewmodel.AppointmentViewModel

@Composable
fun AppointmentsListScreen(
    userId: Int,
    appointmentViewModel: AppointmentViewModel,
    onNavigateBack: () -> Unit,
    onNavigateToNewAppointment: () -> Unit
) {
    LaunchedEffect(userId) {
        appointmentViewModel.loadUserAppointments(userId)
    }

    val appointments by appointmentViewModel.appointments.collectAsState()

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
                text = "Мои приёмы",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }

        if (appointments.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "📅",
                    fontSize = 56.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = "У вас нет активных приёмов",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Запишитесь на приём к врачу",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp),
                    textAlign = TextAlign.Center
                )

                CustomButton(
                    text = "Записаться на приём",
                    onClick = onNavigateToNewAppointment,
                    isPrimary = true,
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .padding(top = 20.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(appointments) { appointment ->
                    AppointmentCard(
                        appointment = appointment,
                        doctorName = appointment.doctorId.toString(), // TODO: получить имя врача из БД
                        clinicName = appointment.clinicId.toString(), // TODO: получить имя клиники из БД
                        onCancel = {
                            appointmentViewModel.cancelAppointment(appointment.appointmentId)
                        }
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomButton(
                text = "Записаться на новый приём",
                onClick = onNavigateToNewAppointment,
                isPrimary = true,
                modifier = Modifier.fillMaxWidth()
            )

            CustomButton(
                text = "Назад",
                onClick = onNavigateBack,
                isPrimary = false,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}