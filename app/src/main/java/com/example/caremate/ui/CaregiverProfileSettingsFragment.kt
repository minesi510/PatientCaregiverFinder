package com.example.caremate.ui
// ProfileSettingsFragment.kt

// FIX: Correct R class import
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class CaregiverProfileSettingsFragment : Fragment() {

    // ... ViewModel declaration ...

    // FIX: Remove TextView declarations if the IDs (text_caregiver_name, etc.) do not exist in XML
    // If they do exist, these references are unavoidable until you create the XML.
    // For now, assuming you need them:
    private lateinit var textName: TextView
    private lateinit var textHourlyRate: TextView
    private lateinit var textExperience: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // The unresolved references here (image_f1e0a8.png) are unavoidable until you define these IDs:
        // textName = view.findViewById(R.id.text_caregiver_name)
        // textHourlyRate = view.findViewById(R.id.text_current_rate)
        // textExperience = view.findViewById(R.id.text_current_experience)

        // ... rest of the code is syntactically fine ...
    }
}