package com.example.caremate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class SignupActivity : AppCompatActivity() {

     // Lateinit variables for UI components
     private lateinit var emailEditText: TextInputEditText
     private lateinit var passwordEditText: TextInputEditText
     private lateinit var confirmPasswordEditText: TextInputEditText
     private lateinit var signupButton: Button
     private lateinit var loginLink: TextView

     override fun onCreate(savedInstanceState: Bundle?) {
         super.onCreate(savedInstanceState)
         // Ensure you have a layout file named activity_signup.xml
         setContentView(R.layout.activity_signup)

         // Initialize UI components using their IDs from the XML
         emailEditText = findViewById(R.id.et_email)
         passwordEditText = findViewById(R.id.et_password)
         confirmPasswordEditText = findViewById(R.id.et_confirm_password)
         signupButton = findViewById(R.id.btn_signup)
         loginLink = findViewById(R.id.tv_login_link)

         // Set up the listener for the Sign Up button
         signupButton.setOnClickListener {
             handleSignup()
             }

         // Set up the listener for the "Log In" link to navigate to the Login screen
         loginLink.setOnClickListener {
             navigateToLogin()
             }
         }

     private fun handleSignup() {
         val email = emailEditText.text.toString().trim()
         val password = passwordEditText.text.toString()
         val confirmPassword = confirmPasswordEditText.text.toString()

         // --- 1. Basic Input Validation ---
         if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
             Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
             return
             }

         if (password != confirmPassword) {
             Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show()
             return
             }

         // Add more robust validation here (e.g., password strength, email format check)

         // --- 2. Call Authentication Service ---
         // TODO: Integrate Firebase Authentication here.
         // Example:
         // FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
         //     .addOnCompleteListener(this) { task ->
         //         if (task.isSuccessful) {
         //             Toast.makeText(this, "Account created successfully!", Toast.LENGTH_LONG).show()
         //             navigateToMainScreen()
         //         } else {
         //             Toast.makeText(this, "Signup failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
         //         }
         //     }

         // Placeholder for successful signup (remove after implementing Firebase)
         Toast.makeText(this, "Attempting to create account for $email...", Toast.LENGTH_LONG).show()
         // navigateToMainScreen()
         }

     private fun navigateToLogin() {
         // Navigate to your Login Activity (assuming you have one named LoginActivity)
         val intent = Intent(this, AuthActivity::class.java) // AuthActivity will likely be the parent for Login/Signup
         startActivity(intent)
         finish() // Close SignupActivity
         }

     private fun navigateToMainScreen() {
         // Navigate to the main application screen after successful signup
         val intent = Intent(this, MainActivity::class.java)
         startActivity(intent)
         finish() // Close all previous activities
         }
}