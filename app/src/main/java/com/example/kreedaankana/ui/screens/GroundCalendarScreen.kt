package com.example.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kreedaankana.ui.theme.AccentOrange
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.CardWhite
import com.example.kreedaankana.ui.theme.PrimaryGreen
import com.google.firebase.firestore.FirebaseFirestore

data class CalendarBookingItem(
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val timeSlot: String = "",
    val status: String = ""
)

@Composable
fun GroundCalendarScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()

    var bookings by remember { mutableStateOf<List<CalendarBookingItem>>(emptyList()) }
    var message by remember { mutableStateOf("Loading ground bookings...") }

    LaunchedEffect(Unit) {
        db.collection("bookings")
            .get()
            .addOnSuccessListener { result ->

                val bookingList = result.documents.map { document ->
                    CalendarBookingItem(
                        teamName = document.getString("teamName") ?: "",
                        sport = document.getString("sport") ?: "",
                        date = document.getString("date") ?: "",
                        timeSlot = document.getString("timeSlot") ?: "",
                        status = document.getString("status") ?: ""
                    )
                }

                bookings = bookingList

                message = if (bookingList.isEmpty()) {
                    "No ground slots booked yet"
                } else {
                    ""
                }
            }
            .addOnFailureListener {
                message = it.message ?: "Failed to load bookings"
            }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(20.dp)
    ) {
        item {
            Text(
                text = "📅 Ground Calendar",
                fontSize = 28.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (message.isNotEmpty()) {
                Text(
                    text = message,
                    color = PrimaryGreen
                )

                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        items(bookings) { booking ->
            GroundBookingCard(
                teamName = booking.teamName,
                sport = booking.sport,
                date = booking.date,
                timeSlot = booking.timeSlot,
                status = booking.status
            )
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    navController.navigate("book")
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
            ) {
                Text("Book Available Slot")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Back")
            }
        }
    }
}

@Composable
fun GroundBookingCard(
    teamName: String,
    sport: String,
    date: String,
    timeSlot: String,
    status: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Team: $teamName",
                fontSize = 20.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("Sport: $sport")
            Text("Date: $date")
            Text("Time Slot: $timeSlot")
            Text("Status: $status")
        }
    }
}