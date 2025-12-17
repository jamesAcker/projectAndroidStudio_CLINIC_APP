package com.clinic.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clinic.app.data.entity.Doctor
import com.clinic.app.data.repository.DoctorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DoctorViewModel(private val repository: DoctorRepository) : ViewModel() {
    private val _doctors = MutableStateFlow<List<Doctor>>(emptyList())
    val doctors: StateFlow<List<Doctor>> = _doctors.asStateFlow()

    private val _selectedDoctor = MutableStateFlow<Doctor?>(null)
    val selectedDoctor: StateFlow<Doctor?> = _selectedDoctor.asStateFlow()

    init {
        loadDoctors()
    }

    private fun loadDoctors() {
        viewModelScope.launch {
            try {
                val doctorsList = repository.getAllDoctors()
                _doctors.value = doctorsList as List<Doctor>
            } catch (e: Exception) {
                _doctors.value = emptyList()
                e.printStackTrace()
            }
        }
    }

    fun setSelectedDoctor(doctor: Doctor) {
        _selectedDoctor.value = doctor
    }

    fun clearSelectedDoctor() {
        _selectedDoctor.value = null
    }
}