package com.robert.mentalhealth.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    private val _isRegistered = MutableStateFlow(prefs.contains("user_pin"))
    val isRegistered = _isRegistered.asStateFlow()

    private val _userName = MutableStateFlow(prefs.getString("user_name", "User") ?: "User")
    val userName = _userName.asStateFlow()

    fun signUp(name: String, pin: String) {
        prefs.edit().putString("user_name", name).putString("user_pin", pin).apply()
        _userName.value = name
        _isRegistered.value = true
    }

    fun validatePin(pin: String): Boolean {
        return pin == prefs.getString("user_pin", "")
    }
}
