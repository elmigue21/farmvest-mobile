package com.example.farmvest_mobile.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.farmvest_mobile.ui.screen.HomeScreen
import com.example.farmvest_mobile.ui.screens.LoginScreen

//import com.example.farmvest_mobile.ui.screen.DetailsScreen


@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("login") { LoginScreen(navController) }
    }
}
