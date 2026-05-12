package com.example.kreedaankana.data

data class Booking(
    val id: String = "",
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val timeSlot: String = "",
    val status: String = "Booked"
)

data class Challenge(
    val id: String = "",
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val message: String = ""
)

data class TeamProfile(
    val id: String = "",
    val teamName: String = "",
    val captainName: String = "",
    val village: String = "",
    val contact: String = ""
)

data class Score(
    val id: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val result: String = ""
)