package com.ariandev.pedregalmap.ui.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ariandev.pedregalmap.R
import com.ariandev.pedregalmap.ui.theme.SplashGradient
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(2500)
        navController.navigate("form") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier.Companion
            .fillMaxSize()
            .background(SplashGradient),
        contentAlignment = Alignment.Companion.Center
    ) {

        Column(
            horizontalAlignment = Alignment.Companion.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = R.drawable.ic_home),
                contentDescription = "Logo",
                modifier = Modifier.Companion.size(64.dp)
            )
            Spacer(modifier = Modifier.Companion.height(16.dp))

            Text(
                text = "Pedregal Map",
                color = Color.Companion.White,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.Companion.height(48.dp))

            CircularProgressIndicator(
                color = Color.Companion.White,
                strokeWidth = 4.dp
            )
        }
    }
}