package com.example.caremate

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.caremate.adapters.CaregiverAdapter // Correct Import
import com.example.caremate.models.Caregiver      // Correct Import

class PatientHomeFragment : Fragment() {

    // Keep original data set for filtering
    private val allCaregivers = listOf(
        // ... (Caregiver data objects)
        Caregiver(name = "John Smith", skills = "Elder care • Nursing • Child care", rating = 4.8f, reviewCount = 120, profileImageResId = R.drawable.ic_person),
        Caregiver(name = "Alice Ray", skills = "Physiotherapy • Hospice care", rating = 4.5f, reviewCount = 85, profileImageResId = R.drawable.ic_person),
        Caregiver(name = "Mark Lee", skills = "Child care • Special needs", rating = 4.9f, reviewCount = 210, profileImageResId = R.drawable.ic_person)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home_patient, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val searchBar: EditText = view.findViewById(R.id.search_bar)
        val recyclerView: RecyclerView = view.findViewById(R.id.recommended_caregivers_recycler)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // Initialize Adapter with a MUTABLE COPY of the data
        val adapter = CaregiverAdapter(allCaregivers.toMutableList())
        recyclerView.adapter = adapter

        // Implement TextWatcher for Search Filtering
        searchBar.addTextChangedListener(object : TextWatcher {
            // ... (beforeTextChanged and afterTextChanged remain empty) ...
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase()

                // Filter the ORIGINAL (allCaregivers) list
                val filteredList = allCaregivers.filter { caregiver ->
                    caregiver.name.lowercase().contains(query) ||
                            caregiver.skills.lowercase().contains(query)
                }

                // Update the adapter's data set
                adapter.updateList(filteredList)
            }
        })
    }
}
