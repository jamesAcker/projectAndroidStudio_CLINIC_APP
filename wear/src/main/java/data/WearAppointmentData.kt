package data

import viewmodel.WearAppointment

object WearAppointmentData {
    val mockAppointments = listOf(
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
        ),
        WearAppointment(
            appointmentId = 4,
            doctorName = "Елена Михайлова",
            specialization = "Невролог",
            appointmentDate = "21.12.2024",
            appointmentTime = "15:00",
            endTime = "15:20"
        )
    )
    fun getAllAppointments(): List<WearAppointment> = mockAppointments
    fun getAppointmentById(id: Int): WearAppointment? =
        mockAppointments.find { it.appointmentId == id }
    fun getAppointmentsByDate(date: String): List<WearAppointment> =
        mockAppointments.filter { it.appointmentDate == date }
}
