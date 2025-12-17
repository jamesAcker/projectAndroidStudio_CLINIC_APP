package com.clinic.app.data.dao

import androidx.room.*
import androidx.room.Dao
import com.clinic.app.data.entity.User
import com.clinic.app.data.entity.Doctor
import com.clinic.app.data.entity.Clinic
import com.clinic.app.data.entity.Appointment
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    suspend fun getUserByEmailPassword(email: String, password: String): User?

    @Query("SELECT * FROM users WHERE userId = :userId")
    fun getUserById(userId: Int): Flow<User?>

    @Query("SELECT * FROM users WHERE email = :email")
    suspend fun getUserByEmail(email: String): User?

    @Update
    suspend fun updateUser(user: User)

    @Delete
    suspend fun deleteUser(user: User)
}

@Dao
interface DoctorDao {
    @Insert
    suspend fun insertDoctor(doctor: Doctor)

    @Query("SELECT * FROM doctors")
    fun getAllDoctors(): Flow<List<Doctor>>

    @Query("SELECT * FROM doctors WHERE clinicId = :clinicId")
    fun getDoctorsByClinic(clinicId: Int): Flow<List<Doctor>>

    @Query("SELECT * FROM doctors WHERE specialization = :specialization")
    fun getDoctorsBySpecialization(specialization: String): Flow<List<Doctor>>

    @Query("SELECT * FROM doctors WHERE doctorId = :doctorId")
    fun getDoctorById(doctorId: Int): Flow<Doctor?>

    @Update
    suspend fun updateDoctor(doctor: Doctor)

    @Delete
    suspend fun deleteDoctor(doctor: Doctor)
}

@Dao
interface ClinicDao {
    @Insert
    suspend fun insertClinic(clinic: Clinic)

    @Query("SELECT * FROM clinics")
    fun getAllClinics(): Flow<List<Clinic>>

    @Query("SELECT * FROM clinics WHERE clinicId = :clinicId")
    fun getClinicById(clinicId: Int): Flow<Clinic?>

    @Update
    suspend fun updateClinic(clinic: Clinic)

    @Delete
    suspend fun deleteClinic(clinic: Clinic)
}

@Dao
interface AppointmentDao {
    @Insert
    suspend fun insertAppointment(appointment: Appointment)

    @Query("SELECT * FROM appointments WHERE userId = :userId ORDER BY appointmentDate DESC")
    fun getUserAppointments(userId: Int): Flow<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE doctorId = :doctorId ORDER BY appointmentDate ASC")
    fun getDoctorAppointments(doctorId: Int): Flow<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE appointmentId = :appointmentId")
    fun getAppointmentById(appointmentId: Int): Flow<Appointment?>

    @Update
    suspend fun updateAppointment(appointment: Appointment)

    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

    @Query("SELECT * FROM appointments WHERE status = :status ORDER BY appointmentDate DESC")
    fun getAppointmentsByStatus(status: String): Flow<List<Appointment>>
}
