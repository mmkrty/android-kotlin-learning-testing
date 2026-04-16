package com.example.jetpackcomposelearning.data.remote

import kotlinx.coroutines.delay

class AuthService {
    /**
     * Mocks a network login request.
     * Uses [delay] to simulate network latency without blocking the thread.
     */
    suspend fun login(username: String, password: String): String {
        delay(2000) // 2-second mock network delay
        return if (username == "admin" && password == "123") {
            "mock_token_12345"
        } else {
            throw Exception("Invalid credentials")
        }
    }
}
