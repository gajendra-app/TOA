package com.info.toa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.info.toa.repo.LoginRepository
import com.info.toa.service.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null,
    val userName: String? = null
)

class LoginViewModel : ViewModel() {
    private val repository = LoginRepository(RetrofitInstance.api)

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            val result = repository.login(username, password)

            result.onSuccess { response ->
                _uiState.value = LoginUiState(
                    isSuccess = true,
                    userName = "${response.firstName} ${response.lastName}"
                )
            }

            result.onFailure { error ->
                _uiState.value = LoginUiState(
                    errorMessage = error.message ?: "Unknown error"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = LoginUiState()
    }
}