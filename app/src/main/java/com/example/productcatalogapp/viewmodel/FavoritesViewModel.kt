package com.example.productcatalogapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productcatalogapp.data.ProductRepository
import com.example.productcatalogapp.data.local.FavoriteProduct
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    // 1. Room flow (RAW data)
    private val allFavorites = repository.getFavorites()
        .stateIn(
            viewModelScope,
            kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    // 2. FILTERED favorites (THIS is where your combine goes)
    val favorites = combine(
        allFavorites,
        _searchQuery
    ) { list, query ->
        if (query.isBlank()) {
            list
        } else {
            list.filter {
                it.title.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        viewModelScope,
        kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    // 3. update search text
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // 4. remove favorite
    fun removeFavorite(item: FavoriteProduct) {
        viewModelScope.launch {
            repository.deleteFavorite(item)
        }
    }
}