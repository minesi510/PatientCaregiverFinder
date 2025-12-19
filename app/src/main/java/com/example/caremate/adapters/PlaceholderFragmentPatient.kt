package com.example.caremate.adapters


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.caremate.R

// A simple fragment used as a placeholder for sections that aren't fully built yet.
class PlaceholderFragmentPatient(private val title: String) : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_care_plan_section_patient, container, false)
        view.findViewById<TextView>(R.id.sectionTitle).text = title
        return view
    }
}