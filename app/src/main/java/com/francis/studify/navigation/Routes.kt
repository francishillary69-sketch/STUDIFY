package com.francis.studify.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.francis.studify.screens.DashboardScreen
import com.francis.studify.screens.LoginScreen
import com.francis.studify.screens.ProfileScreen
import com.francis.studify.screens.RankingsScreen
import com.francis.studify.screens.RegisterScreen
import com.francis.studify.screens.ResourcesScreen

@Composable
fun StudifyApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("dashboard") {
            DashboardScreen(navController)
        }

        composable("rankings") {
            RankingsScreen()
        }

        composable("resources") {
            ResourcesScreen()
        }

        composable("profile") {
            ProfileScreen()
        }
    }
}
