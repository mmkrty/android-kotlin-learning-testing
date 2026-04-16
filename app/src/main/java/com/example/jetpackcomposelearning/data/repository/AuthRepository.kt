package com.example.jetpackcomposelearning.data.repository

import com.example.jetpackcomposelearning.data.remote.AuthService

/**
 * Repository that abstracts the data source for authentication.
 */
class AuthRepository(private val authService: AuthService) {
    
    /**
     * Executes the login and catches any exceptions to return a [Result].
     */
    suspend fun login(user: String, pass: String): Result<String> {
        return try {
            val token = authService.login(user, pass)
            Result.success(token)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
