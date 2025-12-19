package com.example.caremate.ui

// Import delegates for ViewModel access
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.R
import com.example.caremate.adapters.TransactionHistoryAdapterCaregiver
import com.example.caremate.viewmodels.CaregiverDashboardViewModel

class CaregiverEarningsFragment : Fragment() {

    // 1. Initialize ViewModel using activityViewModels() delegate
    private val viewModel: CaregiverDashboardViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_earnings_caregiver, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val historyRecyclerView: RecyclerView = view.findViewById(R.id.recycler_history)
        historyRecyclerView.layoutManager = LinearLayoutManager(context)

        // --- LiveData Observation ---

        // 2. Observe Transaction History
        viewModel.transactions.observe(viewLifecycleOwner) { transactions ->
            // Update RecyclerView with real data
            historyRecyclerView.adapter = TransactionHistoryAdapterCaregiver(transactions)
        }

        // 3. Observe Profile for Income/Upcoming Payment (Mocked for now as these fields
        // aren't explicitly in your CaregiverProfile model, but often derived from transactions)

        // NOTE: For simplicity, we'll keep the summary data as mock/hardcoded for now,
        // as calculating dynamic summary data (total income, next payment) is typically
        // done inside the ViewModel or a Repository.

        // --- Hardcoded Summary Data (for display layout completion) ---
        val totalIncome = 1540.50
        val upcomingPayment = 560.00
        val paymentDate = "Nov 25, 2025"

        // 1. Display Summary Data
        view.findViewById<TextView>(R.id.text_total_income).text = String.format("$%.2f", totalIncome)
        view.findViewById<TextView>(R.id.text_upcoming_payment).text = String.format("$%.2f", upcomingPayment)
        view.findViewById<TextView>(R.id.text_payment_date).text = "Estimated Date: $paymentDate"

    }
}