package com.example.caremate.adapters



import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.caremate.PatientCarePlanMedicationFragment
import com.example.caremate.PatientCarePlanTodayFragment

// Adapter for the ViewPager2 to manage the tabs in the Care Plan screen
class CarePlanPagerAdapterPatient(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    // Define the titles for the tabs
    private val tabTitles = listOf("Today", "Medication", "Goals", "Documents")

    override fun getItemCount(): Int = tabTitles.size

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> PatientCarePlanTodayFragment()
            1 -> PatientCarePlanMedicationFragment()
            // Placeholder for future tabs (Goals, Documents)
            2 -> PlaceholderFragmentPatient("Patient Goals")
            3 -> PlaceholderFragmentPatient("Care Documents")
            else -> PlaceholderFragmentPatient("Error")
        }
    }

    fun getTabTitle(position: Int): String {
        return tabTitles[position]
    }
}