package com.example.jetpackcomposelearning.data.remote

import android.util.Log
import kotlinx.coroutines.delay

private const val TAG = "AuthService"

class AuthService {
    /**
     * Mocks a network login request.
     * Uses [delay] to simulate network latency without blocking the thread.
     */
    suspend fun login(username: String, password: String): String {
        Log.d(TAG, "login: Starting login request for user: $username on thread: ${Thread.currentThread().name}")
        
        delay(2000) // 2-second mock network delay
        
        Log.d(TAG, "login: Resuming after delay on thread: ${Thread.currentThread().name}")

        return if (username == "admin" && password == "123") {
            Log.d(TAG, "login: Success")
            "mock_token_12345"
        } else {
            Log.e(TAG, "login: Failure - Invalid credentials")
            throw Exception("Invalid credentials")
        }
    }
}
