package com.example.caremate

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.adapters.MessageAdapterPatient // Corrected import
import com.example.caremate.models.PatientMessage // Corrected import
import java.util.Date
import java.util.UUID // Added missing UUID import

class PatientChatFragment : Fragment() {

    private lateinit var messageAdapter: MessageAdapterPatient
    private lateinit var recyclerView: RecyclerView
    private lateinit var inputMessage: EditText
    private lateinit var sendButton: ImageButton

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_chat_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.messages_recycler_view)
        inputMessage = view.findViewById(R.id.input_message_text)
        sendButton = view.findViewById(R.id.button_send)

        val mockMessages: List<PatientMessage> = getMockMessages()
        // Corrected adapter initialization
        messageAdapter = MessageAdapterPatient(mockMessages.toMutableList())

        val layoutManager = LinearLayoutManager(context)
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = messageAdapter
        recyclerView.scrollToPosition(mockMessages.size - 1)

        sendButton.setOnClickListener {
            sendMessage()
        }
    }

    private fun sendMessage() {
        val text = inputMessage.text.toString().trim()
        if (text.isNotEmpty()) {
            val newMessage = PatientMessage(
                id = UUID.randomUUID().toString(),
                text = text,
                timestamp = Date().time,
                isSentByPatient = true
            )

            messageAdapter.addMessage(newMessage)
            recyclerView.scrollToPosition(messageAdapter.itemCount - 1)
            inputMessage.setText("")
        }
    }

    private fun getMockMessages(): List<PatientMessage> {
        return listOf(
            PatientMessage("m1", "Hello Alice, I have an appointment for Thursday.", Date().time - 500000, true),
            PatientMessage("m2", "Yes, I see it. I'll arrive at 9 AM sharp.", Date().time - 400000, false),
            PatientMessage("m3", "Just checking, should I bring any specific supplies?", Date().time - 300000, true),
            PatientMessage("m4", "No, I bring my own basic supplies. Just ensure the key is left where we discussed.", Date().time - 200000, false)
        )
    }
}