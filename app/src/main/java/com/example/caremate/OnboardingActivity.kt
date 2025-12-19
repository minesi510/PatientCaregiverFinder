package com.example.caremate

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var userPreference: UserPreference // Correct type (the wrapper class)
    private lateinit var btnAction: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        // Correctly instantiate the UserPreference wrapper class
        userPreference = UserPreference(this)

        viewPager = findViewById(R.id.viewPagerOnboarding)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayoutIndicator)
        btnAction = findViewById(R.id.btnAction)

        // 1. Setup the Adapter
        val adapter = OnboardingPagerAdapter(this) // Assuming OnboardingPagerAdapter is available
        viewPager.adapter = adapter

        // 2. Attach TabLayout to ViewPager2 for the indicator dots
        TabLayoutMediator(tabLayout, viewPager) { _, _ ->
            // No custom logic needed here, just linking the dots to the pages
        }.attach()

        // 3. Handle Skip/Next/Finish button click
        btnAction.setOnClickListener {
            val currentItem = viewPager.currentItem
            val totalItems = adapter.itemCount

            if (currentItem == totalItems - 1) {
                // User is on the last page and taps "FINISH"
                completeOnboarding()
            } else {
                // User is on a previous page and taps "NEXT"
                viewPager.setCurrentItem(currentItem + 1, true)
            }
        }

        // 4. Handle Page Change Listeners
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)

                val lastPageIndex = adapter.itemCount - 1

                // Check if R.string resources are defined, otherwise use hardcoded text as fallback
                val nextText = try { getString(R.string.onboarding_next) } catch (e: Exception) { "NEXT" }
                val finishText = try { getString(R.string.onboarding_finish) } catch (e: Exception) { "FINISH" }

                if (position == lastPageIndex) {
                    // On the last page, change button text to FINISH
                    btnAction.text = finishText
                } else {
                    // Otherwise, change button text to NEXT
                    btnAction.text = nextText
                }
            }
        })
    }

    // --- Onboarding Completion Logic ---
    private fun completeOnboarding() {
        // 1. Set the flag so the splash screen skips this next time.
        // NOTE: We don't set userPreference.setFirstTimeLaunch(false) here,
        // because SplashActivity handles setting this flag *before* navigation.
        // If your SplashActivity logic is:
        // if (isFirstTimeLaunch) { setFirstTimeLaunch(false); start Onboarding }
        // then this step is not strictly needed here, but it's often safer.
        userPreference.setFirstTimeLaunch(false)

        // 2. Navigate to the User Preference Setup Screen
        // FIX: Navigate to the actual PreferenceSetupActivity
        val intent = Intent(this, PreferenceSetupActivity::class.java)
        startActivity(intent)
        finish() // Close the onboarding activity
    }
}