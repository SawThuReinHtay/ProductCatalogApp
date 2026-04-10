package com.example.productcatalogapp.viewmodel

import com.example.productcatalogapp.data.ProductRepository

class ProductDetailViewModelFactory(
    private val repository: ProductRepository
) : androidx.lifecycle.ViewModelProvider.Factory {

    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return ProductDetailViewModel(repository) as T
    }
}