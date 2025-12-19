package com.example.caremate



import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
// import androidx.navigation.fragment.findNavController // For real navigation
import com.google.android.material.textfield.TextInputEditText
import java.util.*
import kotlin.math.abs

class PatientBookingFormFragment : Fragment() {

    // Caregiver ID passed from the previous screen (CaregiverProfileFragment)
    private var caregiverId: String? = null

    // Variables to store selected date and time
    private val calendar = Calendar.getInstance()
    private var selectedStartTime: Int = -1
    private var selectedEndTime: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Retrieve the caregiverId from arguments (assuming it was passed)
        // caregiverId = arguments?.getString("caregiverId")
        caregiverId = "CG001" // Mock ID for testing
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_booking_form_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Display Caregiver Info (Simulated)
        val cgNameText = view.findViewById<TextView>(R.id.caregiver_booking_name)
        cgNameText.text = "Booking Alice Ray (\$25 / hr)"

        // 2. Setup Date/Time Pickers
        setupTimePickers(view)

        // 3. Setup Confirmation Button
        view.findViewById<Button>(R.id.button_confirm_booking).setOnClickListener {
            handleConfirmation(view)
        }
    }

    private fun setupTimePickers(view: View) {
        val startDateButton = view.findViewById<Button>(R.id.button_select_start_date)
        val startTimeButton = view.findViewById<Button>(R.id.button_select_start_time)
        val endTimeButton = view.findViewById<Button>(R.id.button_select_end_time)
        val hoursSummary = view.findViewById<TextView>(R.id.total_hours_summary)

        // Date Picker
        startDateButton.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, dayOfMonth ->
                    calendar.set(year, month, dayOfMonth)
                    startDateButton.text = "$dayOfMonth/${month + 1}/$year"
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        // Start Time Picker
        startTimeButton.setOnClickListener {
            TimePickerDialog(
                requireContext(),
                { _, hourOfDay, minute ->
                    selectedStartTime = hourOfDay * 60 + minute // Store as minutes
                    startTimeButton.text = String.format("%02d:%02d", hourOfDay, minute)
                    updateBookingSummary(hoursSummary)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false // 12-hour format
            ).show()
        }

        // End Time Picker
        endTimeButton.setOnClickListener {
            TimePickerDialog(
                requireContext(),
                { _, hourOfDay, minute ->
                    selectedEndTime = hourOfDay * 60 + minute // Store as minutes
                    endTimeButton.text = String.format("%02d:%02d", hourOfDay, minute)
                    updateBookingSummary(hoursSummary)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false // 12-hour format
            ).show()
        }
    }

    private fun updateBookingSummary(summaryTextView: TextView) {
        if (selectedStartTime != -1 && selectedEndTime != -1) {
            val totalMinutes = abs(selectedEndTime - selectedStartTime)
            val totalHours = totalMinutes.toDouble() / 60.0

            summaryTextView.text = String.format(
                "Total estimated time: %.1f hours (%.2f total cost at \$25/hr)",
                totalHours,
                totalHours * 25.0 // Mock Rate
            )
        } else {
            summaryTextView.text = "Please select both start and end times."
        }
    }

    private fun handleConfirmation(view: View) {
        val patientName = view.findViewById<TextInputEditText>(R.id.input_patient_name).text.toString().trim()
        val location = view.findViewById<TextInputEditText>(R.id.input_service_location).text.toString().trim()

        // Basic validation
        if (patientName.isEmpty() || location.isEmpty() || selectedStartTime == -1 || selectedEndTime == -1) {
            Toast.makeText(context, "Please complete all fields and select times.", Toast.LENGTH_LONG).show()
            return
        }

        if (selectedEndTime <= selectedStartTime) {
            Toast.makeText(context, "End time must be after start time.", Toast.LENGTH_LONG).show()
            return
        }

        Toast.makeText(context, "Booking confirmed! Proceeding to Payment.", Toast.LENGTH_SHORT).show()

        // Action: Navigate to the Payment screen, passing the calculated total and booking details
        // findNavController().navigate(R.id.action_bookingForm_to_paymentFragment, bundleWithBookingDetails)
    }
}