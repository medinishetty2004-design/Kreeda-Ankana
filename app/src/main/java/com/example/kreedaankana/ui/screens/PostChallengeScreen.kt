package com.example.kreedaankana.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kreedaankana.ui.theme.AccentOrange
import com.example.kreedaankana.ui.theme.BackgroundGray
import com.example.kreedaankana.ui.theme.PrimaryGreen
import com.example.kreedaankana.viewmodel.KreedaViewModel

@Composable
fun PostChallengeScreen(navController: NavController) {

    val viewModel: KreedaViewModel = viewModel()

    var teamName by remember { mutableStateOf("") }
    var sport by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var challenge by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundGray)
            .padding(20.dp)
    ) {
        Text("➕ Post Challenge", fontSize = 28.sp, color = PrimaryGreen)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = teamName,
            onValueChange = { teamName = it },
            label = { Text("Team Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = sport,
            onValueChange = { sport = it },
            label = { Text("Sport Type") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Match Date") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = challenge,
            onValueChange = { challenge = it },
            label = { Text("Challenge Message") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (
                    teamName.isBlank() ||
                    sport.isBlank() ||
                    date.isBlank() ||
                    challenge.isBlank()
                ) {
                    message = "Please fill all fields"
                } else {
                    viewModel.postChallenge(
                        teamName = teamName,
                        sport = sport,
                        date = date,
                        challengeMessage = challenge
                    ) { success, msg ->
                        message = msg
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = AccentOrange)
        ) {
            Text("Post Challenge")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(message, color = PrimaryGreen)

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