package com.example.caremate.models

data class JobRequest(
    val id: Long, // FIXED: Changed from String to Long to match incoming integer literal
    val patientId: String, // FIXED: Changed from Long to String to match incoming String
    val patientName: String,
    val location: String,
    val careDuration: String,
    val patientType: String
)

data class AcceptedJob(
    val jobId: String,
    val patientName: String,
    val status: String, // "Ongoing" or "Completed"
    val scheduledTime: String
)

data class CaregiverProfile(
    val id: String,
    val name: String,
    val rating: Double,
    val experienceYears: Int,
    val hourlyRate: Double,
    val isVerified: Boolean
)

data class Transaction(
    val transactionId: String,
    val description: String,
    val date: String,
    val amount: Double
)

