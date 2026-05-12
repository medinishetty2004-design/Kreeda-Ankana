package com.example.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.CardWhite
import com.example.kreedaankana.ui.theme.PrimaryGreen

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
    ) {

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(20.dp)
        ) {

            item {

                Text(
                    text = "🏏 Kreeda-Ankana",
                    fontSize = 30.sp,
                    color = PrimaryGreen
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Village Sports Organizer Platform",
                    fontSize = 16.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(24.dp))

                FeatureCard(
                    title = "📅 Ground Calendar",
                    subtitle = "See available and booked slots"
                ) {
                    navController.navigate("calendar")
                }

                FeatureCard(
                    title = "🏟 Book Slot",
                    subtitle = "Reserve ground for your team"
                ) {
                    navController.navigate("book")
                }

                FeatureCard(
                    title = "⚔ Challenge Board",
                    subtitle = "Reply to sports challenges"
                ) {
                    navController.navigate("challenges")
                }

                FeatureCard(
                    title = "➕ Post Challenge",
                    subtitle = "Create a new sports challenge"
                ) {
                    navController.navigate("post")
                }

                FeatureCard(
                    title = "🏆 Score Wall",
                    subtitle = "View latest match results"
                ) {
                    navController.navigate("scores")
                }

                FeatureCard(
                    title = "👥 Team Profile",
                    subtitle = "Manage profile and logout"
                ) {
                    navController.navigate("profile")
                }

                FeatureCard(
                    title = "📋 My Bookings",
                    subtitle = "View your booked ground slots"
                ) {
                    navController.navigate("myBookings")
                }

                FeatureCard(
                    title = "ℹ️ About App",
                    subtitle = "Know more about Kreeda-Ankana"
                ) {
                    navController.navigate("about")
                }

                Spacer(modifier = Modifier.height(90.dp))
            }
        }

        BottomNavBar(navController)
    }
}

@Composable
fun FeatureCard(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .clickable {
                onClick()
            },
        colors = CardDefaults.cardColors(
            containerColor = CardWhite
        ),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier.padding(14.dp)
        ) {

            Text(
                text = title,
                fontSize = 20.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun BottomNavBar(navController: NavController) {

    NavigationBar(
        containerColor = PrimaryGreen
    ) {

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("home") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("🏠")
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("calendar") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("📅")
            },
            label = {
                Text("Ground")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("challenges") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("⚔")
            },
            label = {
                Text("Challenge")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("scores") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("🏆")
            },
            label = {
                Text("Scores")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("profile") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("👥")
            },
            label = {
                Text("Profile")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("about") {
                    launchSingleTop = true
                }
            },
            icon = {
                Text("ℹ️")
            },
            label = {
                Text("About")
            }
        )
    }
}