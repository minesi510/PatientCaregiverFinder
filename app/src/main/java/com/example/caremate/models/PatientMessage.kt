package com.example.caremate.models

data class PatientMessage(
    val id: String,
    val text: String,
    val timestamp: Long,
    val isSentByPatient: Boolean // true for patient message, false for caregiver
)