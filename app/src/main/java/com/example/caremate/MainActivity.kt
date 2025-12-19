package com.example.caremate

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.caremate.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var userPreference: UserPreference // ⭐ NEW: Reference to preferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize UserPreference
        userPreference = UserPreference(this)

        // 1. Get the NavHostFragment instance and its NavController
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment

        navController = navHostFragment.navController

        // 2. Call the function to set up navigation based on the saved user role
        setupAppNavigation(userPreference.getUserRole())
    }

    // ----------------------------------------------------------------------
    // Removed onLoginSuccess() and updateUserStateAndNavigate()
    // Reason: Login should launch MainActivity, not happen inside it.
    // ----------------------------------------------------------------------

    /**
     * Handles setting the appropriate navigation graph and BottomNavigationView menu
     * based on the user's role retrieved from preferences.
     */
    /**
     * Handles setting the appropriate navigation graph and BottomNavigationView menu
     * based on the user's role retrieved from preferences.
     */
    private fun setupAppNavigation(role: String) {

        val userRoleIsCaregiver = (role == "Caregiver")

        // Hide any loading views (if they were visible from a splash/loading state)
        binding.loadingText.visibility = View.GONE
        binding.mainProgressBar.visibility = View.GONE

        // a. Determine the correct graph and menu based on role
        val graphResId = if (userRoleIsCaregiver) {
            R.navigation.nav_graph_caregiver
        } else {
            R.navigation.nav_graph_patient
        }

        val menuResId = if (userRoleIsCaregiver) {
            R.menu.bottom_nav_menu_caregiver
        } else {
            R.menu.bottom_nav_menu_patient
        }

        // b. 1. Set the NavController's graph dynamically
        navController.setGraph(graphResId)

        // b. 2. Set the BottomNavigationView's menu dynamically
        // Clearing and inflating the new menu must happen before connecting to the NavController.
        binding.navView.menu.clear()
        binding.navView.inflateMenu(menuResId)

        // b. 3. Connect the new dynamic menu to the controller and show it
        // This connects the menu item IDs to the destination IDs in the new graph.
        binding.navView.setupWithNavController(navController)

        // Ensure the bottom navigation bar is visible after setup
        binding.navView.visibility = View.VISIBLE
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}