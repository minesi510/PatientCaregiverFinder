package com.example.caremate.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R
import com.example.caremate.adapters.JobRequestsAdapterCaregiver
import com.example.caremate.models.JobRequest // Import the model

class CaregiverJobRequestsFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var jobRequestsAdapter: JobRequestsAdapterCaregiver

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_job_requests_caregiver, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_job_requests)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // FIX: Mock Data updated to use the exact parameters of the JobRequest class
        val mockRequests = listOf(
            JobRequest(
                id = 1L, // FIX: Type mismatch (String but Long was expected) - Now a Long
                patientId = "P101", // FIX: No value passed for patientId - Now required
                patientName = "Alice Smith",
                location = "123 Main St", // FIX: No value passed for location - Now required
                careDuration = "4 hours", // FIX: No value passed for careDuration - Now required
                patientType = "Elder Care"
            ),
            JobRequest(
                id = 2L, // FIX: Type mismatch - Now a Long
                patientId = "P102", // FIX: No value passed for patientId
                patientName = "Bob Johnson",
                location = "456 Oak Ave", // FIX: No value passed for location
                careDuration = "8 hours", // FIX: No value passed for careDuration
                patientType = "Post-Op Recovery"
            ),
            JobRequest(
                id = 3L, // FIX: Type mismatch - Now a Long
                patientId = "P103", // FIX: No value passed for patientId
                patientName = "Charlie Brown",
                location = "789 Pine Ln", // FIX: No value passed for location
                careDuration = "14 hours", // FIX: No value passed for careDuration
                patientType = "Child Care"
            )
        )

        jobRequestsAdapter = JobRequestsAdapterCaregiver(mockRequests, ::handleJobAction)
        recyclerView.adapter = jobRequestsAdapter
    }

    private fun handleJobAction(request: JobRequest, action: String) {
        val message = when (action) {
            "ACCEPT" -> "Accepted job for ${request.patientName}."
            "IGNORE" -> "Ignored job for ${request.patientName}."
            else -> ""
        }
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}