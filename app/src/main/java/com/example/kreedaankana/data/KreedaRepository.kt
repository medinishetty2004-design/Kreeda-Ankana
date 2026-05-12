package com.example.kreedaankana.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class KreedaRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun registerUser(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) onResult(true, "Registration Successful")
                else onResult(false, it.exception?.message ?: "Error")
            }
    }

    fun loginUser(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) onResult(true, "Login Successful")
                else onResult(false, it.exception?.message ?: "Error")
            }
    }

    fun saveTeamProfile(
        teamName: String,
        captainName: String,
        villageName: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val currentUser = auth.currentUser ?: return onResult(false, "User not logged in")

        val profileData = hashMapOf(
            "email" to (currentUser.email ?: ""),
            "teamName" to teamName,
            "captainName" to captainName,
            "villageName" to villageName
        )

        db.collection("teamProfiles")
            .document(currentUser.uid)
            .set(profileData)
            .addOnSuccessListener { onResult(true, "Profile Saved Successfully") }
            .addOnFailureListener { onResult(false, it.message ?: "Save Failed") }
    }

    fun getTeamProfile(onResult: (String, String, String) -> Unit) {
        val currentUser = auth.currentUser ?: return

        db.collection("teamProfiles")
            .document(currentUser.uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val teamName = document.getString("teamName") ?: ""
                    val captainName = document.getString("captainName") ?: ""
                    val villageName = document.getString("villageName") ?: ""

                    onResult(teamName, captainName, villageName)
                }
            }
    }

    fun saveBooking(
        teamName: String,
        sport: String,
        date: String,
        timeSlot: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val currentUser = auth.currentUser ?: return onResult(false, "User not logged in")

        val bookingId = db.collection("bookings").document().id

        val bookingData = hashMapOf(
            "bookingId" to bookingId,
            "userId" to currentUser.uid,
            "email" to (currentUser.email ?: ""),
            "teamName" to teamName,
            "sport" to sport,
            "date" to date,
            "timeSlot" to timeSlot,
            "status" to "Booked"
        )

        db.collection("bookings")
            .document(bookingId)
            .set(bookingData)
            .addOnSuccessListener { onResult(true, "Slot Booked Successfully") }
            .addOnFailureListener { onResult(false, it.message ?: "Booking Failed") }
    }

    fun postChallenge(
        teamName: String,
        sport: String,
        date: String,
        challengeMessage: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val currentUser = auth.currentUser ?: return onResult(false, "User not logged in")

        val challengeId = db.collection("challenges").document().id

        val challengeData = hashMapOf(
            "challengeId" to challengeId,
            "userId" to currentUser.uid,
            "email" to (currentUser.email ?: ""),
            "teamName" to teamName,
            "sport" to sport,
            "date" to date,
            "challengeMessage" to challengeMessage,
            "status" to "Open"
        )

        db.collection("challenges")
            .document(challengeId)
            .set(challengeData)
            .addOnSuccessListener { onResult(true, "Challenge Posted Successfully") }
            .addOnFailureListener { onResult(false, it.message ?: "Post Failed") }
    }

    fun logoutUser() {
        auth.signOut()
    }
}