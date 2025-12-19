package com.example.caremate.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R // FIX: Changed to use the correct project R file
import com.example.caremate.models.PatientMessage // FIX: Changed to use the correct models package

class MessageAdapterPatient(private val messages: MutableList<PatientMessage>) :
    RecyclerView.Adapter<MessageAdapterPatient.MessageViewHolder>() {

    // Constants to determine the view type
    private val VIEW_TYPE_SENT = 1
    private val VIEW_TYPE_RECEIVED = 2

    inner class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val messageText: TextView = view.findViewById(R.id.message_text)
    }

    override fun getItemViewType(position: Int): Int {
        val message = messages[position]
        // Check if the message was sent by the patient (YOU)
        return if (message.isSentByPatient) VIEW_TYPE_SENT else VIEW_TYPE_RECEIVED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val layoutId = if (viewType == VIEW_TYPE_SENT) {
            // R.layout.item_message_sent must exist in res/layout/
            R.layout.item_message_sent_patient
        } else {
            // R.layout.item_message_received must exist in res/layout/
            R.layout.item_message_received_patient
        }
        val view = LayoutInflater.from(parent.context).inflate(layoutId, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        holder.messageText.text = messages[position].text
        // In a real app, you might also format and show the timestamp
    }

    override fun getItemCount() = messages.size

    // Helper function to add a new message and scroll to the bottom
    fun addMessage(message: PatientMessage) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }
}