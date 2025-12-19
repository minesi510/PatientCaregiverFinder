package com.example.caremate.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.caremate.models.AcceptedJob
import com.example.caremate.models.CaregiverProfile
import com.example.caremate.models.JobRequest
import com.example.caremate.models.Transaction

class CaregiverDashboardViewModel : ViewModel() {

    // ... LiveData declarations remain the same ...
    private val _profile = MutableLiveData<CaregiverProfile>()
    val profile: LiveData<CaregiverProfile> = _profile
    private val _jobRequests = MutableLiveData<List<JobRequest>>()
    val jobRequests: LiveData<List<JobRequest>> = _jobRequests
    private val _ongoingJobs = MutableLiveData<List<AcceptedJob>>()
    val ongoingJobs: LiveData<List<AcceptedJob>> = _ongoingJobs
    private val _completedJobs = MutableLiveData<List<AcceptedJob>>()
    val completedJobs: LiveData<List<AcceptedJob>> = _completedJobs
    private val _transactions = MutableLiveData<List<Transaction>>()
    val transactions: LiveData<List<Transaction>> = _transactions


    init {
        loadCaregiverData()
    }

    private fun loadCaregiverData() {
        // Mock Profile Data
        _profile.value = CaregiverProfile(
            id = "1",
            name = "Dr. Jane Doe",
            rating = 4.8,
            experienceYears = 5,
            hourlyRate = 25.00,
            isVerified = true
        )

        // Mock Job Requests
        _jobRequests.value = listOf(
            JobRequest(
                id = 1L, // FIX 1: Type mismatch (String but Long expected) - Changed to Long
                patientId = "P101", // FIX 2: No value passed for patientId - Added required parameter
                patientName = "Alice Smith",
                location = "10 mi away", // FIX 3: No value passed for location - Added required parameter
                careDuration = "4 hours", // FIX 4: No value passed for careDuration - Added required parameter
                patientType = "Elder Care"
            ),
            JobRequest(
                id = 2L, // FIX 1: Type mismatch - Changed to Long
                patientId = "P102", // FIX 2: Added required parameter
                patientName = "Bob Johnson",
                location = "5 mi away", // FIX 3: Added required parameter
                careDuration = "8 hours", // FIX 4: Added required parameter
                patientType = "Post-Op Recovery"
            )
        )

        // Mock Accepted Jobs
        _ongoingJobs.value = listOf(
            AcceptedJob("101", "Ethan Hunt", "Ongoing", "Mon, Wed, Fri (9am - 1pm)"),
            AcceptedJob("102", "Lara Croft", "Ongoing", "Daily (3pm - 7pm)")
        )
        _completedJobs.value = listOf(
            AcceptedJob("201", "Tony Stark", "Completed", "Last visited: Oct 15")
        )

        // Mock Transactions
        _transactions.value = listOf(
            Transaction("1", "Service - Ethan Hunt (4h)", "Nov 14, 2025", 100.00),
            Transaction("2", "Service - Lara Croft (Daily)", "Nov 12, 2025", 80.00)
        )
    }

    // ... Action functions remain the same ...
    fun updateHourlyRate(newRate: Double) {
        val currentProfile = _profile.value ?: return
        _profile.value = currentProfile.copy(hourlyRate = newRate)
    }

    fun acceptJob(job: JobRequest) { // Resolved
        // 1. Remove from requests list
        val currentRequests = _jobRequests.value.orEmpty().toMutableList()
        currentRequests.remove(job)
        _jobRequests.value = currentRequests

        // 2. Add to ongoing jobs list
        val newAcceptedJob = AcceptedJob(
            jobId = job.id.toString(), // Convert Long ID back to String for AcceptedJob
            patientName = job.patientName,
            status = "Ongoing",
            scheduledTime = job.careDuration // FIX: Used careDuration instead of non-existent durationHours
        )
        val currentOngoing = _ongoingJobs.value.orEmpty().toMutableList()
        currentOngoing.add(newAcceptedJob)
        _ongoingJobs.value = currentOngoing
    }
}