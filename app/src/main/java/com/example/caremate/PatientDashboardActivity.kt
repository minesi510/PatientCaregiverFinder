package com.example.caremate

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class PatientDashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard_patient) // We need to create this XML file

        // 1. Find the NavHostFragment (where our screens will be swapped)
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // 2. Find the Bottom Navigation View
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav_view)

        // 3. Connect the Bottom Nav to the NavController
        bottomNav.setupWithNavController(navController)
    }
}