package com.example.caremate.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
// FIX 1: Import R from the correct project package
import com.example.caremate.R
// FIX 2: Import Transaction from the correct models package
import com.example.caremate.models.Transaction
import java.util.Locale

class TransactionHistoryAdapterCaregiver(
     private val transactions: List<Transaction>,
    // ADDITION: Optional click listener callback function
    private val onItemClicked: (Transaction) -> Unit = {}
) : RecyclerView.Adapter<TransactionHistoryAdapterCaregiver.TransactionViewHolder>() {

     class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
         // NOTE: Ensure these IDs (text_description, text_date, text_amount) match your item_transaction.xml
         val description: TextView = view.findViewById(R.id.text_description)
         val date: TextView = view.findViewById(R.id.text_date)
         val amount: TextView = view.findViewById(R.id.text_amount)
         }

     override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
         val view = LayoutInflater.from(parent.context)
         .inflate(R.layout.item_transaction_caregiver, parent, false)
         return TransactionViewHolder(view)
         }

     override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
         val transaction = transactions[position]

         holder.description.text = transaction.description
         holder.date.text = transaction.date

        // Use + sign since transactions are earnings
         holder.amount.text = String.format(Locale.US, "+$%.2f", transaction.amount)

        // ADDITION: Set click listener on the entire item view
        holder.itemView.setOnClickListener {
            onItemClicked(transaction)
        }
         }

     override fun getItemCount() = transactions.size
}