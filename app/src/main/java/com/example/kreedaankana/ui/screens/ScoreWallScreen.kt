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
import com.example.kreedaankana.ui.theme.AccentOrange
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.CardWhite
import com.example.kreedaankana.ui.theme.PrimaryGreen
import com.google.firebase.firestore.FirebaseFirestore

data class ScoreItem(
    val matchId: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val scoreA: String = "",
    val scoreB: String = "",
    val winner: String = "",
    val sport: String = "",
    val date: String = ""
)

@Composable
fun ScoreWallScreen(navController: NavController) {

    val db = FirebaseFirestore.getInstance()

    var scores by remember {
        mutableStateOf<List<ScoreItem>>(emptyList())
    }

    var message by remember {
        mutableStateOf("")
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    LaunchedEffect(Unit) {

        db.collection("scores")
            .addSnapshotListener { result, error ->

                if (error != null) {

                    isLoading = false
                    message = error.message ?: "Error loading scores"

                    return@addSnapshotListener
                }

                if (result != null) {

                    val scoreList = result.documents.map { document ->

                        ScoreItem(
                            matchId = document.getString("matchId") ?: "",
                            teamA = document.getString("teamA") ?: "",
                            teamB = document.getString("teamB") ?: "",
                            scoreA = document.getString("scoreA") ?: "",
                            scoreB = document.getString("scoreB") ?: "",
                            winner = document.getString("winner") ?: "",
                            sport = document.getString("sport") ?: "",
                            date = document.getString("date") ?: ""
                        )
                    }

                    scores = scoreList
                    isLoading = false

                    message = if (scoreList.isEmpty()) {
                        "No scores available"
                    } else {
                        ""
                    }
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
                text = "🏆 Score Wall",
                fontSize = 30.sp,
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

            if (!isLoading && scores.isEmpty()) {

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
                        modifier = Modifier.padding(24.dp)
                    ) {

                        Text(
                            text = "🏆 No Match Scores",
                            fontSize = 22.sp,
                            color = PrimaryGreen
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Match results will appear here.",
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }

        items(scores) { score ->

            ScoreCard(score)
        }

        item {

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentOrange
                )
            ) {

                Text("Back")
            }
        }
    }
}

@Composable
fun ScoreCard(score: ScoreItem) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 14.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardWhite
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "${score.teamA} VS ${score.teamB}",
                fontSize = 22.sp,
                color = PrimaryGreen
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Sport: ${score.sport}",
                color = Color.Gray
            )

            Text(
                text = "Date: ${score.date}",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "${score.teamA}: ${score.scoreA}",
                fontSize = 18.sp
            )

            Text(
                text = "${score.teamB}: ${score.scoreB}",
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "🏅 Winner: ${score.winner}",
                fontSize = 18.sp,
                color = AccentOrange
            )
        }
    }
}