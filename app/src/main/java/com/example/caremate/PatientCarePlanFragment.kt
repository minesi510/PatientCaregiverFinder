package com.example.caremate


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.caremate.adapters.CarePlanPagerAdapterPatient
// 1. FIX: Change the import to the correct class name
import com.example.caremate.databinding.FragmentCarePlanPatientBinding
import com.google.android.material.tabs.TabLayoutMediator

class PatientCarePlanFragment : Fragment() {

    // 2. FIX: Change the type of _binding
    private var _binding: FragmentCarePlanPatientBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // 3. FIX: Change the class used for inflation
        _binding = FragmentCarePlanPatientBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Initialize the Adapter
        val adapter = CarePlanPagerAdapterPatient(requireActivity())
        binding.carePlanViewPager.adapter = adapter

        // 2. Attach the TabLayout to the ViewPager2
        TabLayoutMediator(binding.carePlanTabLayout, binding.carePlanViewPager) { tab, position ->
            // Set the tab title based on the position
            tab.text = adapter.getTabTitle(position)
        }.attach()

        // Optional: Set the initial tab to "Today"
        binding.carePlanViewPager.setCurrentItem(0, false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}