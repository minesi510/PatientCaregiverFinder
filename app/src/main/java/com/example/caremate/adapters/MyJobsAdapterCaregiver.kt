package com.example.caremate.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R
import com.example.caremate.models.AcceptedJob // Assumed correct model import

class MyJobsAdapterCaregiver(
    private val jobs: List<AcceptedJob>,
    private val onItemClicked: (job: AcceptedJob) -> Unit
) : RecyclerView.Adapter<MyJobsAdapterCaregiver.MyJobViewHolder>() {

    class MyJobViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val patientName: TextView = view.findViewById(R.id.text_patient_name)
        val schedule: TextView = view.findViewById(R.id.text_schedule)
        val status: TextView = view.findViewById(R.id.text_job_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyJobViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_my_job_caregiver, parent, false)
        return MyJobViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyJobViewHolder, position: Int) {
        val job = jobs[position]

        holder.patientName.text = job.patientName
        holder.schedule.text = job.scheduledTime
        holder.status.text = job.status

        // Dynamic styling based on status
        if (job.status == "Ongoing") {
            // R.drawable.bg_status_ongoing will now resolve
            holder.status.setBackgroundResource(R.drawable.bg_status_ongoing)
            // Note: R.color.white is a standard Android resource, using it as fallback
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, android.R.color.white))
        } else {
            // R.drawable.bg_status_completed will now resolve
            holder.status.setBackgroundResource(R.drawable.bg_status_completed)
            // Note: R.color.black is a standard Android resource, using it as fallback
            holder.status.setTextColor(ContextCompat.getColor(holder.itemView.context, android.R.color.black))
        }

        holder.itemView.setOnClickListener {
            onItemClicked(job)
        }
    }

    override fun getItemCount() = jobs.size
}