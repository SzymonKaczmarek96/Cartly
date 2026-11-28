package com.example.cartly.presentation.registrationsuccess

import android.util.Log.i
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class RegistrationSuccessViewModel : ViewModel() {

    private val _state = MutableStateFlow(RegistrationSuccessState(""))
    val state = _state.asStateFlow()

    fun changeCode(code: String) {
        _state.value = _state.value.copy(code = code)
    }

    private fun verifyCode(code: String) {
        when {
        }

    }

}