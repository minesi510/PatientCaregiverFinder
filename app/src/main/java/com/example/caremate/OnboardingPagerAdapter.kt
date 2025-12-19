package com.example.caremate

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class OnboardingPagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {

    // Define the content for the two screens
    // Each element is a Triple: (Title, Description, Image Resource ID)
    private val onboardingScreens = arrayOf(
        // Screen 1: Focus on finding the patient's needs
        Triple(
            "Find Personalized Care",
            "Tell us your specific needs, and we'll instantly match you with certified caregivers in your area.",
            R.drawable.logo // Placeholder: Re-use your existing logo
        ),
        // Screen 2: Focus on connecting and communication
        Triple(
            "Connect & Communicate Instantly",
            "Chat directly with caregivers, review their profiles, and schedule interviews—all within the app.",
            R.drawable.ic_onboarding_connect // Placeholder: The new icon we created
        )
    )

    // Returns the total number of onboarding screens (which is 2)
    override fun getItemCount(): Int = onboardingScreens.size

    // This method is called by the ViewPager2 to create the Fragment for the given position
    override fun createFragment(position: Int): Fragment {
        val (title, description, imageRes) = onboardingScreens[position]

        // Pass the unique content data to the reusable OnboardingFragment
        return OnboardingFragment.newInstance(title, description, imageRes)
    }
}