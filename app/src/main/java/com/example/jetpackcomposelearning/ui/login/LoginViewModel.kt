package com.example.jetpackcomposelearning.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcomposelearning.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Represents the different states of the Login UI.
 */
sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val username: String) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun onLoginClicked(user: String, pass: String) {
        _uiState.value = LoginUiState.Loading

        viewModelScope.launch {
            val result = repository.login(user, pass)
            
            _uiState.value = result.fold(
                onSuccess = { LoginUiState.Success(user) },
                onFailure = { LoginUiState.Error(it.message ?: "Unknown error") }
            )
        }
    }

    fun logout() {
        _uiState.value = LoginUiState.Idle
    }
}
