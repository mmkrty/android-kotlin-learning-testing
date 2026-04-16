package com.example.jetpackcomposelearning.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcomposelearning.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for the Login screen.
 * It uses [viewModelScope] to manage the lifecycle of the login coroutine.
 */
class LoginViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _loginStatus = MutableStateFlow<String>("Please Login")
    val loginStatus = _loginStatus.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    fun onLoginClicked(user: String, pass: String) {
        // Start loading
        _isLoading.value = true
        _loginStatus.value = "Authenticating..."

        // Launch a coroutine in the scope of the ViewModel
        // If the ViewModel is destroyed, this coroutine is automatically cancelled.
        viewModelScope.launch {
            val result = repository.login(user, pass)
            
            _isLoading.value = false
            _loginStatus.value = result.fold(
                onSuccess = { "Success! Logged in as $user" },
                onFailure = { "Error: ${it.message ?: "Unknown error"}" }
            )
        }
    }
}
