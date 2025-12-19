package com.example.caremate.ui
// MyJobsFragment.kt

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
// Import delegates for ViewModel access
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import com.example.caremate.R
import com.example.caremate.adapters.MyJobsAdapterCaregiver
import com.example.caremate.models.AcceptedJob
import com.example.caremate.viewmodels.CaregiverDashboardViewModel // Import your ViewModel

class CaregiverMyJobsFragment : Fragment() {

    // 1. Initialize ViewModel using activityViewModels() delegate
    private val viewModel: CaregiverDashboardViewModel by activityViewModels()

    // Declare RecyclerViews at the class level (optional, but cleaner)
    private lateinit var ongoingRecyclerView: RecyclerView
    private lateinit var completedRecyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_my_jobs_caregiver, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 2. Initialize RecyclerView views
        ongoingRecyclerView = view.findViewById(R.id.recycler_ongoing_jobs)
        completedRecyclerView = view.findViewById(R.id.recycler_completed_jobs)

        // Setup Layout Managers
        ongoingRecyclerView.layoutManager = LinearLayoutManager(context)
        completedRecyclerView.layoutManager = LinearLayoutManager(context)

        // Setup initial empty adapters (or set them in the observation below)

        // --- LiveData Observation ---

        // 3. Observe Ongoing Jobs LiveData
        viewModel.ongoingJobs.observe(viewLifecycleOwner) { jobs ->
            // Use the observed data to update the RecyclerView
            ongoingRecyclerView.adapter = MyJobsAdapterCaregiver(jobs, ::handleJobDetails)
        }

        // 4. Observe Completed Jobs LiveData
        viewModel.completedJobs.observe(viewLifecycleOwner) { jobs ->
            // Use the observed data to update the RecyclerView
            completedRecyclerView.adapter = MyJobsAdapterCaregiver(jobs, ::handleJobDetails)
        }
    }

    // Function to handle tapping on a job item (e.g., view patient details)
    private fun handleJobDetails(job: AcceptedJob) {
        Toast.makeText(context, "Viewing details for ${job.patientName}", Toast.LENGTH_SHORT).show()
        // In a real app, this would navigate to a Job Detail screen
    }
}