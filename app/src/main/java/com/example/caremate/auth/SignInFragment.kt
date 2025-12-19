package com.example.caremate.auth

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.caremate.MainActivity
import com.example.caremate.UserPreference
import com.example.caremate.databinding.FragmentSignInBinding

class SignInFragment : Fragment() {

    private var _binding: FragmentSignInBinding? = null
    // This property is only valid between onCreateView and onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Initialize the binding object
        _binding = FragmentSignInBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up click listener for the main Sign In button
        binding.btnSignIn.setOnClickListener {
            // In a real app, you would validate credentials here.
            // For this project, we simulate a successful login.
            simulateSuccessfulLogin()
        }

        // Placeholder actions for the navigation links
        binding.tvSignUpLink.setOnClickListener {
            Toast.makeText(requireContext(), "Navigating to Sign Up...", Toast.LENGTH_SHORT).show()
            // In a real app, you would use Navigation Component to navigate to the SignUpFragment
        }

        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(requireContext(), "Navigating to Forgot Password...", Toast.LENGTH_SHORT).show()
            // In a real app, you would navigate to the ForgotPasswordFragment
        }
    }

    /**
     * Simulates a successful authentication process.
     * Sets the user's session state and transitions to the main app flow.
     */
    private fun simulateSuccessfulLogin() {
        // 1. Get the session manager
        val userPreference = UserPreference(requireContext())

        // 2. Set the user state to logged in
        userPreference.setLoggedIn(true)

        // Optional: Show a success message
        Toast.makeText(requireContext(), "Login Successful!", Toast.LENGTH_SHORT).show()

        // 3. Start the Main Activity and clear the Auth Activity stack
        val intent = Intent(activity, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)

        // Finish the AuthActivity host
        activity?.finish()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}