package com.example.oprosssmd.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.oprosssmd.ui.SurveyListScreen
import com.example.oprosssmd.ui.SurveyDetailScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        // 📋 Экран списка
        composable("list") {
            SurveyListScreen()
        }

        // 📄 Экран деталей
        composable("detail") {
            SurveyDetailScreen()
        }
    }
}