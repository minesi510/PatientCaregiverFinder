package com.example.caremate

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_authentication)
        // No additional setup needed here, NavHostFragment handles the navigation.
    }
}