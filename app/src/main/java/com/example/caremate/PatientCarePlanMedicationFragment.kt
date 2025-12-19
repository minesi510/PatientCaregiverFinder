package com.example.caremate


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PatientCarePlanMedicationFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_care_plan_section_patient, container, false)
        view.findViewById<TextView>(R.id.sectionTitle).text = "Medication Schedule and Refills"
        return view
    }
}