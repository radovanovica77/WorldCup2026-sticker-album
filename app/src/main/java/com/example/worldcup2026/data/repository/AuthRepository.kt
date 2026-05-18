package com.example.worldcup2026.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton
import java.util.Date

@Singleton
class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUser get() = auth.currentUser
    val isLoggedIn get() = auth.currentUser != null

    suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()
            val isAllowed = checkIfAllowed(email)
            if (isAllowed) {
                logLogin(email)
                Result.success(Unit)
            } else {
                auth.signOut()
                Result.failure(Exception("Nemate pristup aplikaciji. Kontaktirajte admina."))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Pogrešan email ili lozinka."))
        }
    }


    private suspend fun checkIfAllowed(email: String): Boolean {
        return try {
            val doc = firestore
                .collection("allowedUsers")
                .document(email)
                .get()
                .await()
            doc.exists()
        } catch (e: Exception) {
            false
        }
    }

    fun logout() = auth.signOut()

    private suspend fun logLogin(email: String) {
        try {
            firestore
                .collection("loginLogs")
                .add(mapOf(
                    "email" to email,
                    "timestamp" to Date(),
                    "device" to android.os.Build.MODEL,
                    "androidVersion" to android.os.Build.VERSION.RELEASE
                ))
                .await()
        } catch (e: Exception) {
            // ne prekidaj login ako log ne uspe
        }
    }
    suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(Exception("Email nije pronađen. Proveri adresu."))
        }
    }
}