package com.clinic.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clinic.app.data.entity.Appointment
import com.clinic.app.data.repository.AppointmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppointmentViewModel(private val appointmentRepository: AppointmentRepository) : ViewModel() {
    private val _appointments = MutableStateFlow<List<Appointment>>(emptyList())
    val appointments: StateFlow<List<Appointment>> = _appointments

    private val _appointmentState = MutableStateFlow<AppointmentState>(AppointmentState.Idle)
    val appointmentState: StateFlow<AppointmentState> = _appointmentState

    fun loadUserAppointments(userId: Int) {
        viewModelScope.launch {
            appointmentRepository.getUserAppointments(userId).collect { appointments ->
                _appointments.value = appointments
            }
        }
    }

    fun bookAppointment(
        userId: Int,
        doctorId: Int,
        clinicId: Int,
        date: String,
        time: String,
        reason: String
    ) {
        viewModelScope.launch {
            try {
                _appointmentState.value = AppointmentState.Loading

                val appointment = Appointment(
                    userId = userId,
                    doctorId = doctorId,
                    clinicId = clinicId,
                    appointmentDate = date,
                    appointmentTime = time,
                    reason = reason
                )
                appointmentRepository.insertAppointment(appointment)
                _appointmentState.value = AppointmentState.Success("Запись создана успешно")
            } catch (e: Exception) {
                _appointmentState.value = AppointmentState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun cancelAppointment(appointmentId: Int) {
        viewModelScope.launch {
            try {
                val appointment = _appointments.value.find { it.appointmentId == appointmentId }
                if (appointment != null) {
                    appointmentRepository.updateAppointment(
                        appointment.copy(status = "CANCELLED")
                    )
                }
            } catch (e: Exception) {
                _appointmentState.value = AppointmentState.Error(e.message ?: "Ошибка")
            }
        }
    }
}

sealed class AppointmentState {
    object Idle : AppointmentState()
    object Loading : AppointmentState()
    data class Success(val message: String) : AppointmentState()
    data class Error(val message: String) : AppointmentState()
}
