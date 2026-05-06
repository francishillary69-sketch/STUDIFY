package com.francis.studify.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DashboardScreen(navController: NavController) {

    Column(modifier = Modifier.padding(16.dp)) {

        HomeCard("Rankings", "View your term rankings") {
            navController.navigate("rankings")
        }

        HomeCard("Resources", "Access study materials") {
            navController.navigate("resources")
        }

        HomeCard("Profile", "Manage your account") {
            navController.navigate("profile")
        }
    }
}
