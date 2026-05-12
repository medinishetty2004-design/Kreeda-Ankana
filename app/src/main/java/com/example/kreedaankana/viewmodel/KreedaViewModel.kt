package com.example.kreedaankana.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kreedaankana.data.KreedaRepository

class KreedaViewModel : ViewModel() {

    private val repository = KreedaRepository()

    fun registerUser(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        repository.registerUser(email, password, onResult)
    }

    fun loginUser(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        repository.loginUser(email, password, onResult)
    }

    fun saveTeamProfile(
        teamName: String,
        captainName: String,
        villageName: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.saveTeamProfile(teamName, captainName, villageName, onResult)
    }

    fun getTeamProfile(onResult: (String, String, String) -> Unit) {
        repository.getTeamProfile(onResult)
    }

    fun saveBooking(
        teamName: String,
        sport: String,
        date: String,
        timeSlot: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.saveBooking(teamName, sport, date, timeSlot, onResult)
    }

    fun postChallenge(
        teamName: String,
        sport: String,
        date: String,
        challengeMessage: String,
        onResult: (Boolean, String) -> Unit
    ) {
        repository.postChallenge(teamName, sport, date, challengeMessage, onResult)
    }

    fun logoutUser() {
        repository.logoutUser()
    }
}