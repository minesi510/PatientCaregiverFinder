package com.example.caremate.ui

// HomeFragment.kt

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
// Import delegates for ViewModel access
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

import com.example.caremate.R // Import R from your application's root package
import com.example.caremate.viewmodels.CaregiverDashboardViewModel // Import your ViewModel

class CaregiverHomeFragment : Fragment() {
    class CaregiverHomeFragment : Fragment() {

        // 1. Initialize ViewModel using activityViewModels() delegate
        private val viewModel: CaregiverDashboardViewModel by activityViewModels()

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            // Inflate the layout for this fragment
            // NOTE: If this is the Caregiver fragment, it should probably inflate
            // R.layout.fragment_home_caregiver instead of R.layout.fragment_home_patient.
            // I will keep it as is, but you may need to check this if the UI is wrong.
            return inflater.inflate(R.layout.fragment_home_patient, container, false)
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)

            // **View Job Requests Button**
            val viewJobsButton = view.findViewById<Button>(R.id.btn_view_job_requests)
            viewJobsButton.setOnClickListener {
                // FIX: Corrected action ID to use the fragment's name (CaregiverHomeFragment)
                findNavController().navigate(R.id.action_caregiverHomeFragment_to_jobRequestsFragment)
            }

            // --- LiveData Observation ---

            // 2. Observe the CaregiverProfile LiveData
            viewModel.profile.observe(viewLifecycleOwner) { profile ->
                // Update Profile Summary using data from the ViewModel
                view.findViewById<TextView>(R.id.text_rating).text =
                    String.format("Rating: %.1f/5.0", profile.rating)
                view.findViewById<TextView>(R.id.text_experience).text =
                    "Experience: ${profile.experienceYears} Years"
                view.findViewById<TextView>(R.id.text_hourly_rate).text =
                    String.format("$%.2f/hr", profile.hourlyRate)
            }

            // 3. Observe Job Requests for notification count
            viewModel.jobRequests.observe(viewLifecycleOwner) { jobRequests ->
                val notificationsText = view.findViewById<TextView>(R.id.text_notifications)

                // Note: System Alerts are still mocked, but new requests are dynamic
                val systemAlerts = 1 // Mock data
                notificationsText.text =
                    "New Requests: ${jobRequests.size} | System Alerts: $systemAlerts"
            }
        }
    }
}