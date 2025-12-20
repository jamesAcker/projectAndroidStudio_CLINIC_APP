package com.clinic.wear.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import ui.AppointmentsScreen
import viewmodel.WearAppointmentViewModel

class MainActivity : ComponentActivity() {

    private lateinit var appointmentViewModel: WearAppointmentViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appointmentViewModel = ViewModelProvider(this).get(WearAppointmentViewModel::class.java)
        appointmentViewModel.loadMockAppointments()

        setContent {
            AppointmentsScreen(appointmentViewModel)
        }
    }
}