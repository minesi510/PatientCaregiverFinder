package com.example.caremate.models



data class Caregiver(
    val name: String,
    val skills: String, // e.g., "Elder care • Nursing • Child care"
    val rating: Float,
    val reviewCount: Int,
    val profileImageResId: Int
)