package com.example.kreedaankana.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kreedaankana.ui.screens.AboutScreen
import com.example.kreedaankana.ui.screens.BookSlotScreen
import com.example.kreedaankana.ui.screens.ChallengeBoardScreen
import com.example.kreedaankana.ui.screens.GroundCalendarScreen
import com.example.kreedaankana.ui.screens.HomeScreen
import com.example.kreedaankana.ui.screens.LoginScreen
import com.example.kreedaankana.ui.screens.MyBookingsScreen
import com.example.kreedaankana.ui.screens.PostChallengeScreen
import com.example.kreedaankana.ui.screens.ScoreWallScreen
import com.example.kreedaankana.ui.screens.SplashScreen
import com.example.kreedaankana.ui.screens.TeamProfileScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        // Splash
        composable("splash") {
            SplashScreen(navController)
        }

        // Login
        composable("login") {
            LoginScreen(navController)
        }

        // Home
        composable("home") {
            HomeScreen(navController)
        }

        // Ground Calendar
        composable("calendar") {
            GroundCalendarScreen(navController)
        }

        // Book Slot
        composable("book") {
            BookSlotScreen(navController)
        }

        // Challenge Board
        composable("challenges") {
            ChallengeBoardScreen(navController)
        }

        // Post Challenge
        composable("post") {
            PostChallengeScreen(navController)
        }

        // Score Wall
        composable("scores") {
            ScoreWallScreen(navController)
        }

        // Team Profile
        composable("profile") {
            TeamProfileScreen(navController)
        }

        // About App
        composable("about") {
            AboutScreen(navController)
        }

        // NEW MY BOOKINGS SCREEN
        composable("myBookings") {
            MyBookingsScreen(navController)
        }
    }
}