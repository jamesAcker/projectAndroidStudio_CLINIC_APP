package com.clinic.app.data.repository

import com.clinic.app.data.dao.AppointmentDao
import com.clinic.app.data.dao.ClinicDao
import com.clinic.app.data.dao.DoctorDao
import com.clinic.app.data.dao.UserDao
import com.clinic.app.data.entity.Appointment
import com.clinic.app.data.entity.Clinic
import com.clinic.app.data.entity.Doctor
import com.clinic.app.data.entity.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun loginUser(email: String, password: String): User? {
        return userDao.getUserByEmailPassword(email, password)
    }

    suspend fun checkEmailExists(email: String): Boolean {
        return userDao.getUserByEmail(email) != null
    }

    fun getUserById(userId: Int): Flow<User?> {
        return userDao.getUserById(userId)
    }

    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }
}

class DoctorRepository(private val doctorDao: DoctorDao) {

    suspend fun getAllDoctors(): List<Doctor> {
        return doctorDao.getAllDoctors().first()
    }

    fun getDoctorsByClinic(clinicId: Int): Flow<List<Doctor>> {
        return doctorDao.getDoctorsByClinic(clinicId)
    }

    fun getDoctorsBySpecialization(specialization: String): Flow<List<Doctor>> {
        return doctorDao.getDoctorsBySpecialization(specialization)
    }

    fun getDoctorById(doctorId: Int): Flow<Doctor?> {
        return doctorDao.getDoctorById(doctorId)
    }

    suspend fun insertDoctor(doctor: Doctor) {
        doctorDao.insertDoctor(doctor)
    }
}

class ClinicRepository(private val clinicDao: ClinicDao) {

    fun getAllClinics(): Flow<List<Clinic>> {
        return clinicDao.getAllClinics()
    }

    fun getClinicById(clinicId: Int): Flow<Clinic?> {
        return clinicDao.getClinicById(clinicId)
    }

    suspend fun insertClinic(clinic: Clinic) {
        clinicDao.insertClinic(clinic)
    }
}

class AppointmentRepository(private val appointmentDao: AppointmentDao) {

    fun getUserAppointments(userId: Int): Flow<List<Appointment>> {
        return appointmentDao.getUserAppointments(userId)
    }

    fun getDoctorAppointments(doctorId: Int): Flow<List<Appointment>> {
        return appointmentDao.getDoctorAppointments(doctorId)
    }

    suspend fun insertAppointment(appointment: Appointment) {
        appointmentDao.insertAppointment(appointment)
    }

    suspend fun updateAppointment(appointment: Appointment) {
        appointmentDao.updateAppointment(appointment)
    }

    suspend fun deleteAppointment(appointment: Appointment) {
        appointmentDao.deleteAppointment(appointment)
    }

    fun getAppointmentsByStatus(status: String): Flow<List<Appointment>> {
        return appointmentDao.getAppointmentsByStatus(status)
    }
}