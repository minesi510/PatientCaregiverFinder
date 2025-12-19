package com.example.caremate

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// ⚠️ IMPORTANT: Replace 'SignInActivity' with the actual name of your login/sign-in screen activity.
// Assuming you have a UserPreference class in com.caremate
class PreferenceSetupActivity : AppCompatActivity() {

    private lateinit var userPreference: UserPreference
    private var selectedRole: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preference_setup)

        // Initialize UserPreference (same as in SplashActivity)
        userPreference = UserPreference(this)

        // Find views (assuming IDs for buttons)
        val btnCaregiver = findViewById<Button>(R.id.btn_role_caregiver)
        val btnPatient = findViewById<Button>(R.id.btn_role_patient)
        val btnFinishSetup = findViewById<Button>(R.id.btn_finish_setup)

        // --- Role Selection Logic ---
        btnCaregiver.setOnClickListener {
            selectedRole = "Caregiver" // Update selected role
            Toast.makeText(this, "Selected: Caregiver", Toast.LENGTH_SHORT).show()
            // Optional: Visually highlight the selected button
        }

        btnPatient.setOnClickListener {
            selectedRole = "Patient"
            Toast.makeText(this, "Selected: Patient", Toast.LENGTH_SHORT).show()
            // Optional: Visually highlight the selected button
        }

        // --- Finalization Logic ---
        btnFinishSetup.setOnClickListener {
            handleSetupCompletion()
        }
    }

    private fun handleSetupCompletion() {
        if (selectedRole == null) {
            Toast.makeText(this, "Please select your role first.", Toast.LENGTH_LONG).show()
            return
        }

        // 1. Save the selected role
        userPreference.setUserRole(selectedRole!!)

        // 2. 🚨 CRITICAL STEP: Mark preference setup as complete
        userPreference.setPreferenceSetupComplete(true)

        // Log the action
        Log.d("PrefSetupActivity", "Preferences saved: Role=$selectedRole, Setup Complete=true")

        // 3. Navigate to the Sign-In screen (updated navigation)
        navigateToSignIn()
    }

    private fun navigateToSignIn() {
        // ➡️ Change 'MainActivity::class.java' to your Sign-In/Login Activity class name
        val intent = Intent(this, SignInActivity::class.java)

        // Clear the back stack so the user cannot press back to this setup screen
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}