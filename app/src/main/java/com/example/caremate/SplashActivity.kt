package com.example.caremate

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    // Note: Make sure the UserPreference class is in the same package or imported correctly.
    private lateinit var userPreference: UserPreference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        // Initialize the preference manager
        userPreference = UserPreference(this)

        // Launch navigation logic in a coroutine
        lifecycleScope.launch {
            // Delay of 5000ms (5 seconds)
            delay(5000)

            // --- THE UPDATED NAVIGATION LOGIC ---
            val intent = when {
                // Check 1: IS IT THE VERY FIRST TIME?
                // If true, go to Onboarding. The flag is set to false in the preference helper
                // when the user completes onboarding, or here if we assume it should only run once.
                userPreference.isFirstTimeLaunch() -> {
                    Log.d("SplashActivity", "-> OnboardingActivity (First Launch)")
                    // IMPORTANT: Set this flag to false AFTER deciding to go to onboarding
                    // (It's often safer to set this *in* the OnboardingActivity when the user clicks 'Finish')
                    // For safety here:
                    // userPreference.setFirstTimeLaunch(false)
                    Intent(this@SplashActivity, OnboardingActivity::class.java)
                }

                // Check 2: IS PREFERENCE SETUP NEEDED?
                !userPreference.isPreferenceSetupComplete() -> {
                    Log.d("SplashActivity", "-> PreferenceSetupActivity (Setup needed)")
                    Intent(this@SplashActivity, PreferenceSetupActivity::class.java)
                }

                // Check 3: IS USER LOGGED IN?
                userPreference.isLoggedIn() -> {
                    Log.d("SplashActivity", "-> MainActivity (Logged In)")
                    Intent(this@SplashActivity, MainActivity::class.java)
                }


                // Check 4: OTHERWISE (Not logged in)
                else -> {
                    Log.d("SplashActivity", "-> AuthActivity (Needs Login/Auth)")
                    // Use AuthActivity if it contains your SignIn and SignUp fragments
                    Intent(this@SplashActivity, AuthActivity::class.java)
                }
            }

            // Start the destination activity and finish the splash screen
            startActivity(intent)
            finish()
        }
    }
}