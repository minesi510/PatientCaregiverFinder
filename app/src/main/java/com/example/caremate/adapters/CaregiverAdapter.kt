package com.example.caremate.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R // Required to access R.id and R.layout
import com.example.caremate.models.Caregiver

// FIX: Changed 'val' to 'var' and 'List<Caregiver>' to 'MutableList<Caregiver>'
class CaregiverAdapter(private var caregivers: MutableList<Caregiver>) :
    RecyclerView.Adapter<CaregiverAdapter.CaregiverViewHolder>() {

    // 1. ViewHolder: Holds references to the views
    inner class CaregiverViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.profileImageResId)
        val nameTextView: TextView = itemView.findViewById(R.id.txtCaregiverName)
        val skillsTextView: TextView = itemView.findViewById(R.id.txtCaregiverSkill)
        val ratingTextView: TextView = itemView.findViewById(R.id.txtCaregiverRating)
        val hireButton: Button = itemView.findViewById(R.id.btnHire)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CaregiverViewHolder {
        // Assuming your item layout is named item_caregiver_card.xml
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_caregiver_card, parent, false)
        return CaregiverViewHolder(view)
    }

    override fun onBindViewHolder(holder: CaregiverViewHolder, position: Int) {
        val caregiver = caregivers[position]

        holder.imageView.setImageResource(caregiver.profileImageResId)
        holder.nameTextView.text = caregiver.name
        holder.skillsTextView.text = caregiver.skills

        val ratingText = "⭐ ${caregiver.rating} (${caregiver.reviewCount} reviews)"
        holder.ratingTextView.text = ratingText

        holder.hireButton.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Hire button clicked for ${caregiver.name}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount() = caregivers.size

    // 2. updateList Method: Enables search filtering
    fun updateList(newList: List<Caregiver>) {
        // 1. Clear the current list
        caregivers.clear()

        // 2. Add the new, filtered list
        caregivers.addAll(newList)

        // 3. Notify the RecyclerView to refresh
        notifyDataSetChanged()
    }
}