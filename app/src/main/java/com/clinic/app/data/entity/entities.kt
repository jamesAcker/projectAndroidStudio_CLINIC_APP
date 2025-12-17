package com.clinic.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val userId: Int = 0,
    val fullName: String,
    val email: String,
    val phone: String,
    val dateOfBirth: String,
    val insuranceNumber: String,
    val password: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "doctors")
data class Doctor(
    @PrimaryKey(autoGenerate = true)
    val doctorId: Int = 0,
    val fullName: String,
    val specialization: String,
    val clinicId: Int,
    val phone: String,
    val rating: Double = 4.5,
    val experience: Int,
    val workDays: String = "Пн-Пт 09:00-18:00",
    val bio: String = "",
    val imageUrl: String = ""
)

@Entity(tableName = "clinics")
data class Clinic(
    @PrimaryKey(autoGenerate = true)
    val clinicId: Int = 0,
    val name: String,
    val address: String,
    val phone: String,
    val email: String,
    val rating: Double = 4.5,
    val workHours: String = "09:00-18:00",
    val description: String = "",
    val imageUrl: String = ""
)

@Entity(
    tableName = "appointments",
    foreignKeys = [
        androidx.room.ForeignKey(
            entity = User::class,
            parentColumns = ["userId"],
            childColumns = ["userId"],
            onDelete = androidx.room.ForeignKey.CASCADE
        ),
        androidx.room.ForeignKey(
            entity = Doctor::class,
            parentColumns = ["doctorId"],
            childColumns = ["doctorId"],
            onDelete = androidx.room.ForeignKey.CASCADE
        ),
        androidx.room.ForeignKey(
            entity = Clinic::class,
            parentColumns = ["clinicId"],
            childColumns = ["clinicId"],
            onDelete = androidx.room.ForeignKey.CASCADE
        )
    ]
)
data class Appointment(
    @PrimaryKey(autoGenerate = true)
    val appointmentId: Int = 0,
    val userId: Int,
    val doctorId: Int,
    val clinicId: Int,
    val appointmentDate: String,
    val appointmentTime: String,
    val reason: String,
    val status: String = "SCHEDULED",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
