package com.nebyou.afrochat.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nebyou.afrochat.domain.usecases.auth.LoginUseCase
import com.nebyou.afrochat.domain.usecases.auth.RegisterUseCase
import com.nebyou.afrochat.presentation.common.ui.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    private val _uiEvent = MutableSharedFlow<UiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun login(username: String, passwordHash: String) {
        viewModelScope.launch {
            val result = loginUseCase(username, passwordHash)
            if (result.isSuccess) {
                _uiEvent.emit(UiEvent.Navigate("home"))
            } else {
                _uiEvent.emit(UiEvent.ShowToast("Login failed"))
            }
        }
    }
}
