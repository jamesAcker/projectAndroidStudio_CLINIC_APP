package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class WearAppointment(
    val appointmentId: Int,
    val doctorName: String,
    val specialization: String,
    val appointmentDate: String,
    val appointmentTime: String,
    val endTime: String
)

class WearAppointmentViewModel : ViewModel() {

    private val _appointments = MutableStateFlow<List<WearAppointment>>(emptyList())
    val appointments: StateFlow<List<WearAppointment>> = _appointments
    fun loadMockAppointments() {
        _appointments.value = listOf(
            WearAppointment(
                appointmentId = 1,
                doctorName = "Иван Петров",
                specialization = "Кардиолог",
                appointmentDate = "20.12.2024",
                appointmentTime = "10:00",
                endTime = "10:30"
            ),
            WearAppointment(
                appointmentId = 2,
                doctorName = "Мария Сидорова",
                specialization = "Стоматолог",
                appointmentDate = "20.12.2024",
                appointmentTime = "14:00",
                endTime = "14:30"
            ),
            WearAppointment(
                appointmentId = 3,
                doctorName = "Александр Волков",
                specialization = "Терапевт",
                appointmentDate = "21.12.2024",
                appointmentTime = "09:00",
                endTime = "09:20"
            )
        )
    }
}
