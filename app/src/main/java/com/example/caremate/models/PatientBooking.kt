package com.example.caremate.models

data class PatientBooking(
    val id: String,
    val caregiverName: String,
    val serviceLocation: String,
    val startTime: String, // E.g., "2025-11-15 08:00 AM"
    val status: BookingStatus
)

enum class BookingStatus {
    PENDING,
    ACCEPTED,
    ONGOING,
    COMPLETED,
    CANCELLED // Added the necessary CANCELLED status
}