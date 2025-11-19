package com.example.farmvest_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.farmvest_mobile.navigation.AppNavHost
import com.example.farmvest_mobile.ui.theme.FarmvestmobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FarmvestmobileTheme {
                AppNavHost()  // Call your centralized navigation container
            }
        }
    }
}
