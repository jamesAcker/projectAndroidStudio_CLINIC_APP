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
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.clinic.app.ui.components.AppointmentCard
import com.clinic.app.ui.components.CustomButton
import com.clinic.app.viewmodel.AppointmentViewModel
import com.clinic.app.viewmodel.AuthViewModel
import com.clinic.app.viewmodel.DoctorViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    doctorViewModel: DoctorViewModel,
    appointmentViewModel: AppointmentViewModel
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val selectedDoctor by doctorViewModel.selectedDoctor.collectAsState()

    NavHost(
        navController = navController,
        startDestination = if (currentUser != null) "main" else "login"
    ) {
        composable("login") {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = { userId ->
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate("register")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                authViewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate("login") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        composable("main") {
            if (currentUser != null) {
                MainScreen(
                    userId = currentUser!!.userId,
                    authViewModel = authViewModel,
                    doctorViewModel = doctorViewModel,
                    onNavigateToAppointment = {
                        navController.navigate("appointment")
                    },
                    onNavigateToAppointments = {
                        navController.navigate("appointments")
                    },
                    onNavigateToDoctors = {
                        navController.navigate("doctors")
                    },
                    onNavigateToClinics = {
                        navController.navigate("clinics")
                    },
                    onNavigateToProfile = {
                        navController.navigate("profile")
                    },
                    onLogout = {
                        navController.navigate("login") {
                            popUpTo("main") { inclusive = true }
                        }
                    }
                )
            }
        }

        composable("doctors") {
            DoctorsScreen(
                doctorViewModel = doctorViewModel,
                onSelectDoctor = { doctor ->
                    doctorViewModel.setSelectedDoctor(doctor)
                    navController.navigate("appointment")
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("clinics") {
            val doctors by doctorViewModel.doctors.collectAsState()
            val clinicMap = doctors.groupBy { it.clinicId }
            val clinics = clinicMap.entries.mapIndexed { index, (clinicId, doctorList) ->
                com.clinic.app.data.entity.Clinic(
                    clinicId = index + 1,
                    name = "Поликлиника №${index + 1}",
                    address = "г. Москва, ул. Примерная, д.${clinicId}",
                    phone = "+7-999-123-45-${String.format("%02d", clinicId)}",
                    email = "clinic${clinicId}@example.com",
                    rating = 4.5 + clinicId * 0.1
                )
            }

            ClinicsScreen(
                clinics = clinics,
                doctors = doctors,
                onSelectClinic = { clinic ->
                    navController.navigate("main")
                },
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSelectDoctor = { doctor ->
                    doctorViewModel.setSelectedDoctor(doctor)
                    navController.navigate("appointment")
                }
            )
        }

        composable("appointment") {
            if (currentUser != null) {
                val doctors by doctorViewModel.doctors.collectAsState()

                AppointmentScreen(
                    userId = currentUser!!.userId,
                    doctor = selectedDoctor,
                    doctors = doctors,
                    appointmentViewModel = appointmentViewModel,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onBookingSuccess = {
                        appointmentViewModel.loadUserAppointments(currentUser!!.userId)
                        navController.navigate("appointments") {
                            popUpTo("appointment") { inclusive = true }
                        }
                    }
                )
            }
        }

        composable("appointments") {
            if (currentUser != null) {
                val doctors by doctorViewModel.doctors.collectAsState()

                AppointmentsListScreen(
                    userId = currentUser!!.userId,
                    doctors = doctors,
                    appointmentViewModel = appointmentViewModel,
                    onNavigateBack = {
                        navController.navigate("main") {
                            popUpTo("appointments") { inclusive = true }
                        }
                    },
                    onNavigateToNewAppointment = {
                        navController.navigate("appointment")
                    }
                )
            }
        }

        composable("profile") {
            ProfileScreen(
                user = currentUser,
                authViewModel = authViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onEditProfile = {
                }
            )
        }
    }
}

@Composable
fun AppointmentsListScreen(
    userId: Int,
    doctors: List<com.clinic.app.data.entity.Doctor>,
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
                    val doctor = doctors.find { it.doctorId == appointment.doctorId }
                    AppointmentCard(
                        appointment = appointment,
                        doctorName = doctor?.fullName ?: "Неизвестный врач",
                        clinicName = "Поликлиника",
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
            if (appointments.isNotEmpty()) {
                CustomButton(
                    text = "Записаться на новый приём",
                    onClick = onNavigateToNewAppointment,
                    isPrimary = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            CustomButton(
                text = "Назад",
                onClick = onNavigateBack,
                isPrimary = false,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}