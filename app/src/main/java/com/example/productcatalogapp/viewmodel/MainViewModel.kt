package com.example.productcatalogapp.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.productcatalogapp.view.AppDestinations

class MainViewModel : ViewModel() {

    private val _currentDestination = mutableStateOf(AppDestinations.HOME)
    val currentDestination: State<AppDestinations> = _currentDestination

    fun onDestinationChange(destination: AppDestinations) {
        _currentDestination.value = destination
    }
}