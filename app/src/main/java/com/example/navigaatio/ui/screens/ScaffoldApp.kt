package com.example.navigaatio.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") { MainScreen(navController) }
        composable(route = "info") {InfoScreen(navController) }
        composable(route = "settings") { SettingsScreen(navController) }
    }
}

@Composable
fun MainScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun InfoScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

@Composable
fun SettingsScreen(x0: NavHostController) {
    TODO("Not yet implemented")
}

