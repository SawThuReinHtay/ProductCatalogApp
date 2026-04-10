package com.example.productcatalogapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class LoginViewModel : ViewModel() {

    private val correctUsername = "admin"
    private val correctPassword = "1234"

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    fun login(username: String, password: String): Boolean {
        return if (username == correctUsername && password == correctPassword) {
            _isLoggedIn.value = true
            true
        } else {
            false
        }
    }
}