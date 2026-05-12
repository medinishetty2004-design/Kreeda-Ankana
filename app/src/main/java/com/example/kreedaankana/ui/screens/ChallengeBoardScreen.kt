package com.example.kreedaankana.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kreedaankana.ui.theme.AccentOrange
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.CardWhite
import com.example.kreedaankana.ui.theme.PrimaryGreen
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

data class ChallengeItem(
    val challengeId: String = "",
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val challengeMessage: String = "",
    val status: String = ""
)

@Composable
fun ChallengeBoardScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()
    val currentUser = FirebaseAuth.getInstance().currentUser
    val context = LocalContext.current

    var challenges by remember { mutableStateOf<List<ChallengeItem>>(emptyList()) }
    var message by remember { mutableStateOf("") }
    var selectedSport by remember { mutableStateOf("All") }
    var searchText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }

    val sports = listOf("All", "Cricket", "Football", "Kabaddi", "Volleyball")

    val filteredChallenges = challenges.filter { challenge ->
        val sportMatch = selectedSport == "All" || challenge.sport == selectedSport
        val searchMatch =
            challenge.teamName.contains(searchText, ignoreCase = true) ||
                    challenge.sport.contains(searchText, ignoreCase = true) ||
                    challenge.challengeMessage.contains(searchText, ignoreCase = true)

        sportMatch && searchMatch
    }

    LaunchedEffect(Unit) {
        db.collection("challenges")
            .addSnapshotListener { result, error ->

                if (error != null) {
                    isLoading = false
                    message = error.message ?: "Failed to load challenges"
                    return@addSnapshotListener
                }

                if (result != null) {
                    val challengeList = result.documents.map { document ->
                        ChallengeItem(
                            challengeId = document.getString("challengeId") ?: document.id,
                            teamName = document.getString("teamName") ?: "",
                            sport = document.getString("sport") ?: "",
                            date = document.getString("date") ?: "",
                            challengeMessage = document.getString("challengeMessage") ?: "",
                            status = document.getString("status") ?: ""
                        )
                    }

                    challenges = challengeList
                    isLoading = false
                    message = ""
                }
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
                text = "⚔ Challenge Board",
                fontSize = 28.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { navController.navigate("post") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
            ) {
                Text("Post New Challenge")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Search by team, sport or message") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Filter by Sport",
                fontSize = 18.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(8.dp))

            sports.forEach { sport ->
                Button(
                    onClick = { selectedSport = sport },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedSport == sport) PrimaryGreen else AccentOrange
                    )
                ) {
                    Text(sport)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLoading) {
                CircularProgressIndicator(color = PrimaryGreen)
                Spacer(modifier = Modifier.height(20.dp))
            }

            if (!isLoading && filteredChallenges.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = "⚔ No Challenges Available",
                            fontSize = 22.sp,
                            color = PrimaryGreen
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Post a challenge or try another search.",
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        items(filteredChallenges) { challenge ->
            ChallengeCard(
                challengeId = challenge.challengeId,
                team = challenge.teamName,
                sport = challenge.sport,
                date = challenge.date,
                status = challenge.status,
                message = challenge.challengeMessage,

                onAccept = { challengeId ->
                    if (currentUser == null) {
                        Toast.makeText(context, "User not logged in", Toast.LENGTH_SHORT).show()
                    } else {
                        db.collection("challenges")
                            .document(challengeId)
                            .update(
                                mapOf(
                                    "status" to "Accepted",
                                    "acceptedBy" to (currentUser.email ?: ""),
                                    "acceptedByUserId" to currentUser.uid
                                )
                            )
                            .addOnSuccessListener {
                                Toast.makeText(
                                    context,
                                    "Challenge accepted successfully",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                            .addOnFailureListener {
                                Toast.makeText(
                                    context,
                                    it.message ?: "Accept failed",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                    }
                },

                onDelete = { challengeId ->
                    db.collection("challenges")
                        .document(challengeId)
                        .delete()
                        .addOnSuccessListener {
                            Toast.makeText(
                                context,
                                "Challenge deleted successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        .addOnFailureListener {
                            Toast.makeText(
                                context,
                                it.message ?: "Delete failed",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Back")
            }
        }
    }
}

@Composable
fun ChallengeCard(
    challengeId: String,
    team: String,
    sport: String,
    date: String,
    status: String,
    message: String,
    onAccept: (String) -> Unit,
    onDelete: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = team, fontSize = 22.sp, color = PrimaryGreen)

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = "Sport: $sport", fontSize = 14.sp, color = Color.Gray)
            Text(text = "Date: $date", fontSize = 14.sp, color = Color.Gray)
            Text(text = "Status: $status", fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = message, fontSize = 15.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { onAccept(challengeId) },
                enabled = status != "Accepted",
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
            ) {
                Text(if (status == "Accepted") "Already Accepted" else "Accept Challenge")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { onDelete(challengeId) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Delete Challenge")
            }
        }
    }
}