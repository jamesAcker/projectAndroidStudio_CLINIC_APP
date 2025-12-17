package com.clinic.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.clinic.app.data.database.ClinicDatabase
import com.clinic.app.data.entity.Clinic
import com.clinic.app.data.entity.Doctor
import com.clinic.app.data.repository.AppointmentRepository
import com.clinic.app.data.repository.ClinicRepository
import com.clinic.app.data.repository.DoctorRepository
import com.clinic.app.data.repository.UserRepository
import com.clinic.app.ui.screens.AppNavigation
import com.clinic.app.ui.theme.ClinicAppTheme
import com.clinic.app.viewmodel.AppointmentViewModel
import com.clinic.app.viewmodel.AuthViewModel
import com.clinic.app.viewmodel.DoctorViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = ClinicDatabase.getDatabase(this)
        val userRepository = UserRepository(database.userDao())
        val doctorRepository = DoctorRepository(database.doctorDao())
        val clinicRepository = ClinicRepository(database.clinicDao())
        val appointmentRepository = AppointmentRepository(database.appointmentDao())

        val authViewModel = AuthViewModel(userRepository)
        val doctorViewModel = DoctorViewModel(doctorRepository)
        val appointmentViewModel = AppointmentViewModel(appointmentRepository)

        initializeMockData(doctorRepository, clinicRepository)

        setContent {
            ClinicAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    AppNavigation(
                        navController = navController,
                        authViewModel = authViewModel,
                        doctorViewModel = doctorViewModel,
                        appointmentViewModel = appointmentViewModel
                    )
                }
            }
        }
    }

    private fun initializeMockData(
        doctorRepository: DoctorRepository,
        clinicRepository: ClinicRepository
    ) {
        val sharedPref = getSharedPreferences("clinic_app_prefs", Context.MODE_PRIVATE)
        val isInitialized = sharedPref.getBoolean("data_initialized", false)

        if (isInitialized) {
            return
        }

        lifecycleScope.launch {
            try {
                clinicRepository.insertClinic(
                    Clinic(
                        clinicId = 1,
                        name = "Поликлиника №1 'Здоровье'",
                        address = "г. Москва, ул. Тверская, д. 10",
                        phone = "+7-495-111-11-11",
                        email = "clinic1@health.ru",
                        rating = 4.8
                    )
                )

                clinicRepository.insertClinic(
                    Clinic(
                        clinicId = 2,
                        name = "Поликлиника №2 'Медицина'",
                        address = "г. Москва, ул. Арбат, д. 25",
                        phone = "+7-495-222-22-22",
                        email = "clinic2@med.ru",
                        rating = 4.6
                    )
                )

                clinicRepository.insertClinic(
                    Clinic(
                        clinicId = 3,
                        name = "Поликлиника №3 'Лайф'",
                        address = "г. Москва, Красная пл., д. 1",
                        phone = "+7-495-333-33-33",
                        email = "clinic3@life.ru",
                        rating = 4.7
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 1,
                        fullName = "Иван Петров",
                        specialization = "Кардиолог",
                        clinicId = 1,
                        phone = "+7-999-111-11-11",
                        rating = 4.9,
                        experience = 15
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 2,
                        fullName = "Мария Сидорова",
                        specialization = "Терапевт",
                        clinicId = 1,
                        phone = "+7-999-222-22-22",
                        rating = 4.7,
                        experience = 10
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 3,
                        fullName = "Александр Волков",
                        specialization = "Невролог",
                        clinicId = 1,
                        phone = "+7-999-333-33-33",
                        rating = 4.8,
                        experience = 12
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 4,
                        fullName = "Елена Королева",
                        specialization = "Кардиолог",
                        clinicId = 2,
                        phone = "+7-999-444-44-44",
                        rating = 4.6,
                        experience = 8
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 5,
                        fullName = "Дмитрий Смирнов",
                        specialization = "Уролог",
                        clinicId = 2,
                        phone = "+7-999-555-55-55",
                        rating = 4.5,
                        experience = 7
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 6,
                        fullName = "Ольга Романова",
                        specialization = "Гинеколог",
                        clinicId = 2,
                        phone = "+7-999-666-66-66",
                        rating = 4.8,
                        experience = 11
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 7,
                        fullName = "Сергей Козлов",
                        specialization = "Кардиолог",
                        clinicId = 3,
                        phone = "+7-999-777-77-77",
                        rating = 4.9,
                        experience = 20
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 8,
                        fullName = "Анна Морозова",
                        specialization = "Терапевт",
                        clinicId = 3,
                        phone = "+7-999-888-88-88",
                        rating = 4.7,
                        experience = 9
                    )
                )

                doctorRepository.insertDoctor(
                    Doctor(
                        doctorId = 9,
                        fullName = "Виктор Еремин",
                        specialization = "Пульмонолог",
                        clinicId = 3,
                        phone = "+7-999-999-99-99",
                        rating = 4.6,
                        experience = 13
                    )
                )

                sharedPref.edit().putBoolean("data_initialized", true).apply()

            } catch (e: Exception) {
                println("Error initializing mock data: ${e.message}")
            }
        }
    }
}