package com.example.caremate


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class PatientProfileFragment : Fragment() {

    // Input fields references
    private lateinit var inputFullName: TextInputEditText
    private lateinit var inputEmail: TextInputEditText
    private lateinit var inputMedicalNotes: TextInputEditText
    private lateinit var inputEmergencyName: TextInputEditText
    private lateinit var inputEmergencyPhone: TextInputEditText

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Initialize input fields
        inputFullName = view.findViewById(R.id.input_full_name)
        inputEmail = view.findViewById(R.id.input_email)
        inputMedicalNotes = view.findViewById(R.id.input_medical_notes)
        inputEmergencyName = view.findViewById(R.id.input_emergency_name)
        inputEmergencyPhone = view.findViewById(R.id.input_emergency_phone)

        // 2. Load existing data (Simulated)
        loadPatientData()

        // 3. Setup Save Button
        view.findViewById<Button>(R.id.button_save_profile).setOnClickListener {
            saveProfileChanges()
        }
    }

    private fun loadPatientData() {
        // --- TODO: Fetch data from a ViewModel or Database/API here ---

        // Mock Data loading:
        inputFullName.setText("Jane Doe")
        inputEmail.setText("jane.doe@example.com")
        inputMedicalNotes.setText("Asthma (inhaler kept nearby). Mobility: Uses cane for long distances.")
        inputEmergencyName.setText("John Doe (Husband)")
        inputEmergencyPhone.setText("555-123-4567")

        // This is where you would handle potential loading errors or empty states
    }

    private fun saveProfileChanges() {
        val name = inputFullName.text.toString().trim()
        val medicalNotes = inputMedicalNotes.text.toString().trim()
        val emergencyName = inputEmergencyName.text.toString().trim()
        val emergencyPhone = inputEmergencyPhone.text.toString().trim()

        // Basic validation
        if (name.isEmpty() || emergencyName.isEmpty() || emergencyPhone.isEmpty()) {
            Toast.makeText(context, "Name and Emergency Contact fields cannot be empty.", Toast.LENGTH_LONG).show()
            return
        }

        // --- TODO: Package data and send to the backend for update ---

        // Data structure to send (example):
        /*
        val profileData = mapOf(
            "fullName" to name,
            "medicalNotes" to medicalNotes,
            "emergencyContactName" to emergencyName,
            "emergencyContactPhone" to emergencyPhone
        )
        // apiClient.updateProfile(profileData)
        */

        Toast.makeText(context, "Profile changes saved successfully!", Toast.LENGTH_SHORT).show()

        // After successful save, you might navigate back or refresh the view
    }
}