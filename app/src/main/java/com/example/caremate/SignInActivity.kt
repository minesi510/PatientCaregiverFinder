package com.example.caremate

import android.content.Intent
import android.os.Bundle
import android.util.Log // 💡 Import the Log class
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity


// Use a constant for the Log Tag
private const val TAG = "SignInActivity"

class SignInActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        // 1. Find the TextView using its ID from the layout
        val signUpTextView: TextView = findViewById(R.id.tv_sign_up_link)

        // 2. Set the OnClickListener to trigger navigation
        signUpTextView.setOnClickListener {
            // 🚨 Check Logcat after clicking this text!
            // Filter by "SignInActivity" tag to see this message.
            Log.d(TAG, "Sign Up TextView clicked! Attempting navigation.")
            navigateToSignUpScreen()
        }

        // Initialize login button listener, authentication, etc. here
        // ... rest of your initialization code ...
    }

    /**
     * Navigates the user from the Sign In screen to the Sign Up screen.
     */
    private fun navigateToSignUpScreen() {
        // Uses SignupActivity as declared in your AndroidManifest.xml
        val intent = Intent(this, SignupActivity::class.java)
        startActivity(intent)

        // Optional: If you use a clean authentication flow where the user shouldn't
        // return to the Sign In screen via the back button, uncomment finish()
        // finish()
    }
}