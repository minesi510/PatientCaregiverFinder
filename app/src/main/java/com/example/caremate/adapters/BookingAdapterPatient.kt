package com.example.caremate.adapters

// FIX: Corrected R import to the actual project R file
// FIX: Corrected model imports to the actual project model files
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R
import com.example.caremate.models.BookingStatus
import com.example.caremate.models.PatientBooking

class BookingAdapterPatient(
    private val context: Context,
    private val bookings: List<PatientBooking>,
    private val onActionClick: (PatientBooking, ActionType) -> Unit // Callback for button clicks
) : RecyclerView.Adapter<BookingAdapterPatient.BookingViewHolder>() {

    enum class ActionType { CHAT, END_EXTEND }

    inner class BookingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nameText: TextView = view.findViewById(R.id.caregiver_name_text)
        val statusText: TextView = view.findViewById(R.id.booking_status_text)
        val timeLocationText: TextView = view.findViewById(R.id.booking_time_location_text)
        val chatButton: Button = view.findViewById(R.id.chat_button)
        val endExtendButton: Button = view.findViewById(R.id.end_extend_button)
        val actionLayout: ViewGroup = view.findViewById(R.id.action_buttons_layout)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_booking_card_patient, parent, false)
        return BookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val booking = bookings[position]
        holder.nameText.text = "Caregiver: ${booking.caregiverName}"
        holder.timeLocationText.text = "Start: ${booking.startTime} at ${booking.serviceLocation}"

        // --- Logic for Status and Buttons ---
        holder.statusText.text = booking.status.name

        // Determine color based on status
        val statusColorResId = when (booking.status) {
            BookingStatus.ONGOING -> android.R.color.holo_blue_light // Using standard Android colors
            BookingStatus.ACCEPTED -> android.R.color.holo_green_light
            BookingStatus.PENDING -> android.R.color.holo_orange_light
            BookingStatus.COMPLETED, BookingStatus.CANCELLED -> android.R.color.darker_gray
        }

        // Apply color
        holder.statusText.setBackgroundColor(ContextCompat.getColor(context, statusColorResId))

        // Change button visibility based on status
        when (booking.status) {
            BookingStatus.ONGOING, BookingStatus.ACCEPTED -> {
                holder.actionLayout.visibility = View.VISIBLE
                // Set text for the multi-action button
                holder.endExtendButton.text = if (booking.status == BookingStatus.ONGOING) "End" else "Extend"
            }
            else -> {
                holder.actionLayout.visibility = View.GONE
            }
        }

        // Button Click Listeners
        holder.chatButton.setOnClickListener {
            onActionClick(booking, ActionType.CHAT)
        }
        holder.endExtendButton.setOnClickListener {
            onActionClick(booking, ActionType.END_EXTEND)
        }
    }

    override fun getItemCount() = bookings.size
}