package com.example.caremate



import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputLayout
// import androidx.navigation.fragment.findNavController // For real navigation

class PatientPaymentsFragment : Fragment() {

    // Mock data received from BookingFormFragment
    private val totalHours: Double = 4.0
    private val ratePerHour: Double = 25.0
    private val finalAmount: Double = totalHours * ratePerHour // $100.00

    private var selectedPaymentMethod: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_payments_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Display Summary
        view.findViewById<TextView>(R.id.summary_hours).text =
            String.format("Hours: %.1f hours @ $%.2f/hr", totalHours, ratePerHour)

        view.findViewById<TextView>(R.id.summary_total_amount).text =
            String.format("TOTAL: $%.2f", finalAmount)

        // 2. Setup Payment Method Selection
        setupPaymentMethodSelection(view)

        // 3. Setup Final Payment Button
        view.findViewById<Button>(R.id.button_complete_payment).setOnClickListener {
            handleFinalPayment()
        }
    }

    private fun setupPaymentMethodSelection(view: View) {
        val radioGroup = view.findViewById<RadioGroup>(R.id.payment_method_group)
        val cardInputLayout = view.findViewById<TextInputLayout>(R.id.input_card_details_layout)

        radioGroup.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.radio_card -> {
                    selectedPaymentMethod = "Card"
                    cardInputLayout.visibility = View.VISIBLE
                    cardInputLayout.hint = "Card Number"
                }
                R.id.radio_mobile_wallet -> {
                    selectedPaymentMethod = "Mobile Wallet"
                    cardInputLayout.visibility = View.VISIBLE
                    cardInputLayout.hint = "Mobile Wallet/Service ID"
                }
                R.id.radio_cash -> {
                    selectedPaymentMethod = "Cash on Delivery"
                    cardInputLayout.visibility = View.GONE
                }
            }
        }
    }

    private fun handleFinalPayment() {
        if (selectedPaymentMethod.isEmpty()) {
            Toast.makeText(context, "Please select a payment method.", Toast.LENGTH_SHORT).show()
            return
        }

        // --- Core Logic: Call Backend API ---

        // 1. Initiate payment/booking request to your backend server
        //    (This would include the booking details, caregiver ID, and payment method)

        Toast.makeText(context,
            "Processing $selectedPaymentMethod payment for $%.2f...",
            Toast.LENGTH_LONG
        ).show()

        // Simulate a successful transaction after a delay
        // In a real app, this would be inside an asynchronous network call
        view?.postDelayed({
            // 2. After successful backend confirmation:
            Toast.makeText(context, "Booking COMPLETE! Caregiver notified.", Toast.LENGTH_LONG).show()

            // 3. Navigate back to the Home Screen or My Bookings Screen
            // findNavController().popBackStack(R.id.homeFragment, false)
        }, 2000)
    }
}