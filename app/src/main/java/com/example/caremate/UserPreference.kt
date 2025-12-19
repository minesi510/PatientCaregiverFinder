package com.example.caremate

import android.content.Context
import android.content.SharedPreferences

/**
 * Manages all persistent user preferences using SharedPreferences, including
 * app state (onboarding, login) and user-specific data (role, name).
 */
class UserPreference(context: Context) {

    // 1. Constants for SharedPreferences file name and keys
    private val PREFS_NAME = "CareMatePreferences"
    private val KEY_USER_ROLE = "user_role"
    private val KEY_CARED_FOR_NAME = "cared_for_name"
    private val DEFAULT_ROLE = "Patient"

    // REQUIRED for SplashActivity navigation logic:
    private val KEY_FIRST_TIME_LAUNCH = "is_first_time_launch"
    private val KEY_IS_LOGGED_IN = "is_logged_in"

    // NEW KEY REQUIRED FOR THE UPDATED SPLASH FLOW:
    private val KEY_PREF_SETUP_COMPLETE = "is_preference_setup_complete"


    // 2. Initialize SharedPreferences instance
    private val sharedPrefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // --- Role and Name Preferences (Existing) ---
    fun setUserRole(role: String) {
        sharedPrefs.edit().apply { putString(KEY_USER_ROLE, role); apply() }
    }

    fun getUserRole(): String {
        return sharedPrefs.getString(KEY_USER_ROLE, DEFAULT_ROLE) ?: DEFAULT_ROLE
    }

    fun setCaredForName(name: String) {
        sharedPrefs.edit().apply { putString(KEY_CARED_FOR_NAME, name); apply() }
    }

    fun getCaredForName(): String {
        return sharedPrefs.getString(KEY_CARED_FOR_NAME, "") ?: ""
    }


    // --- Onboarding Status (Used by SplashActivity and OnboardingActivity) ---
    /**
     * Saves whether the onboarding has been completed.
     */
    fun setFirstTimeLaunch(isFirstTime: Boolean) {
        sharedPrefs.edit().apply {
            putBoolean(KEY_FIRST_TIME_LAUNCH, isFirstTime)
            apply()
        }
    }

    /**
     * Checks if the app is being launched for the first time (default: true).
     */
    fun isFirstTimeLaunch(): Boolean {
        // Correctly defaults to TRUE if the key is missing (first run)
        return sharedPrefs.getBoolean(KEY_FIRST_TIME_LAUNCH, true)
    }

    // --- Authentication Status ---

    /**
     * Checks if the user is currently marked as logged in (default is false).
     */
    fun isLoggedIn(): Boolean {
        return sharedPrefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    /**
     * Sets the user's login status (called after successful login/logout).
     */
    fun setLoggedIn(isLoggedIn: Boolean) {
        sharedPrefs.edit().apply {
            putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)
            apply()
        }
    }

    // --- Preference Setup Completion Status ---

    /**
     * Checks if the mandatory preference setup step has been completed (default: false).
     */
    fun isPreferenceSetupComplete(): Boolean {
        return sharedPrefs.getBoolean(KEY_PREF_SETUP_COMPLETE, false)
    }

    /**
     * Sets the preference setup completion status (called by UserPreferenceSetupActivity upon saving).
     */
    fun setPreferenceSetupComplete(isComplete: Boolean) {
        sharedPrefs.edit().apply {
            putBoolean(KEY_PREF_SETUP_COMPLETE, isComplete)
            apply()
        }
    }

    // 🚨 NEW DEBUG FUNCTION TO FORCE NAVIGATION TO LOGIN 🚨
    /**
     * FOR DEBUGGING/TESTING: Resets the flags to force navigation to the login screen.
     */
    fun resetAuthAndSetupFlags() {
        sharedPrefs.edit().apply {
            // Set Onboarding as complete (false)
            putBoolean(KEY_FIRST_TIME_LAUNCH, false)
            // Set Preference Setup as complete (true)
            putBoolean(KEY_PREF_SETUP_COMPLETE, true)
            // Set Logged In as false (so it hits the Sign In screen)
            putBoolean(KEY_IS_LOGGED_IN, false)
            apply()
        }
    }

    // --- Utility Function: Clear Session & All Data ---

    /**
     * Clears all user-specific session data (role, name, and login status).
     * The onboarding status (isFirstTimeLaunch) is preserved.
     */
    fun clearSession() {
        sharedPrefs.edit().apply {
            remove(KEY_USER_ROLE)
            remove(KEY_CARED_FOR_NAME)
            setLoggedIn(false) // Use the setter method for consistency
            // NOTE: KEY_PREF_SETUP_COMPLETE is typically preserved
            apply()
        }
    }

    /**
     * ⚠️ Clears ALL data in the SharedPreferences file, including onboarding status.
     */
    fun clearAllData() {
        sharedPrefs.edit().apply {
            clear() // This removes every key, including KEY_FIRST_TIME_LAUNCH
            apply()
        }
    }
}