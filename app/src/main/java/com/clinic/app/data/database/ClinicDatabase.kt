package com.clinic.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.clinic.app.data.dao.AppointmentDao
import com.clinic.app.data.dao.ClinicDao
import com.clinic.app.data.dao.DoctorDao
import com.clinic.app.data.dao.UserDao
import com.clinic.app.data.entity.Appointment
import com.clinic.app.data.entity.Clinic
import com.clinic.app.data.entity.Doctor
import com.clinic.app.data.entity.User

@Database(
    entities = [User::class, Doctor::class, Clinic::class, Appointment::class],
    version = 1,
    exportSchema = false
)
abstract class ClinicDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun doctorDao(): DoctorDao
    abstract fun clinicDao(): ClinicDao
    abstract fun appointmentDao(): AppointmentDao

    companion object {
        @Volatile
        private var INSTANCE: ClinicDatabase? = null

        fun getDatabase(context: Context): ClinicDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ClinicDatabase::class.java,
                    "clinic_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
