package com.example.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.CardWhite
import com.example.kreedaankana.ui.theme.PrimaryGreen
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

data class BookingItem(
    val bookingId: String = "",
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val timeSlot: String = "",
    val status: String = ""
)

@Composable
fun MyBookingsScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()
    val user = FirebaseAuth.getInstance().currentUser

    var bookings by remember {
        mutableStateOf<List<BookingItem>>(emptyList())
    }

    var message by remember {
        mutableStateOf("Loading bookings...")
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(Unit) {
        if (user == null) {
            isLoading = false
            message = "User not logged in"
        } else {
            db.collection("bookings")
                .whereEqualTo("userId", user.uid)
                .addSnapshotListener { result, error ->

                    if (error != null) {
                        isLoading = false
                        message = error.message ?: "Failed to load bookings"
                        return@addSnapshotListener
                    }

                    if (result != null) {
                        val bookingList = result.documents.map { document ->
                            BookingItem(
                                bookingId = document.id,
                                teamName = document.getString("teamName") ?: "",
                                sport = document.getString("sport") ?: "",
                                date = document.getString("date") ?: "",
                                timeSlot = document.getString("timeSlot") ?: "",
                                status = document.getString("status") ?: ""
                            )
                        }

                        bookings = bookingList
                        isLoading = false

                        message = if (bookingList.isEmpty()) {
                            "No bookings found"
                        } else {
                            ""
                        }
                    }
                }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(20.dp)
    ) {

        Text(
            text = "📋 My Bookings",
            fontSize = 28.sp,
            color = PrimaryGreen
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (isLoading) {
            Spacer(modifier = Modifier.height(40.dp))

            CircularProgressIndicator(
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        if (!isLoading && bookings.isEmpty()) {
            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardWhite
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Text(
                        text = "📭 No Bookings Found",
                        fontSize = 22.sp,
                        color = PrimaryGreen
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Your booked grounds will appear here.",
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(bookings) { booking ->
                BookingCard(
                    booking = booking,
                    onDelete = { bookingId ->
                        db.collection("bookings")
                            .document(bookingId)
                            .delete()
                            .addOnSuccessListener {
                                message = "Booking deleted successfully"
                            }
                            .addOnFailureListener {
                                message = it.message ?: "Delete failed"
                            }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryGreen
            )
        ) {
            Text("Back")
        }
    }
}

@Composable
fun BookingCard(
    booking: BookingItem,
    onDelete: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardWhite
        ),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Team: ${booking.teamName}",
                fontSize = 20.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "Sport: ${booking.sport}")
            Text(text = "Date: ${booking.date}")
            Text(text = "Time Slot: ${booking.timeSlot}")
            Text(text = "Status: ${booking.status}")

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    onDelete(booking.bookingId)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text("Delete Booking")
            }
        }
    }
}