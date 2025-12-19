package com.example.caremate.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R
import com.example.caremate.models.JobRequest

class JobRequestsAdapterCaregiver(
    private val requests: List<JobRequest>,
    private val onActionClicked: (JobRequest, String) -> Unit
) : RecyclerView.Adapter<JobRequestsAdapterCaregiver.JobRequestViewHolder>() {

    class JobRequestViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        // ASSUMPTION: The XML IDs have been fixed as per previous steps.
        val patientName: TextView = view.findViewById(R.id.text_patient_name)
        // FIX: The adapter was looking for 'description' and 'text_job_description'
        val jobDescription: TextView = view.findViewById(R.id.text_job_description)
        // FIX: The adapter was looking for 'distance' and 'text_distance'
        val distance: TextView = view.findViewById(R.id.text_distance)
        val duration: TextView = view.findViewById(R.id.text_duration)
        val btnAccept: Button = view.findViewById(R.id.btn_accept_job)
        val btnIgnore: Button = view.findViewById(R.id.btn_ignore_job)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JobRequestViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_job_request_caregiver, parent, false)
        return JobRequestViewHolder(view)
    }

    override fun onBindViewHolder(holder: JobRequestViewHolder, position: Int) {
        val request = requests[position]

        holder.patientName.text = request.patientName

        // FIX: JobRequest no longer has a 'description' field.
        // We'll show the patient type instead, or a placeholder if the type is too short.
        holder.jobDescription.text = "Care Type: ${request.patientType}" // Using patientType as job description placeholder

        // FIX: Replaced request.locationDistance with request.location
        holder.distance.text = request.location

        // FIX: Replaced request.durationHours with request.careDuration
        holder.duration.text = request.careDuration

        // Set up click listeners
        holder.btnAccept.setOnClickListener {
            onActionClicked(request, "ACCEPT")
        }
        holder.btnIgnore.setOnClickListener {
            onActionClicked(request, "IGNORE")
        }
    }

    override fun getItemCount() = requests.size
}