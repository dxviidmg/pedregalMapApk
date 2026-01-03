package com.ariandev.pedregalmap.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ariandev.pedregalmap.ui.form.FormScreen
import com.ariandev.pedregalmap.ui.splash.SplashScreen
import com.ariandev.pedregalmap.ui.success.SuccessScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("form") {
            FormScreen(navController)
        }
        composable("success") {
            SuccessScreen(
                onAccept = {
                    navController.popBackStack("form", inclusive = false)
                }
            )
        }
    }
}