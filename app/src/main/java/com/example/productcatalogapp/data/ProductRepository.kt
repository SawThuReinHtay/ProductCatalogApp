package com.example.productcatalogapp.data

import com.example.productcatalogapp.data.local.FavoriteDao
import com.example.productcatalogapp.data.local.FavoriteProduct
import com.example.productcatalogapp.data.remote.RetrofitInstance
import com.example.productcatalogapp.model.Product

class ProductRepository(private val dao: FavoriteDao) {

    private var cachedProducts: List<Product> = emptyList()

    suspend fun getProducts(): List<Product> {
        val response = RetrofitInstance.api.getProducts()
        cachedProducts = response.products
        return cachedProducts
    }

    fun getProductById(id: Int): Product? {
        return cachedProducts.find { it.id == id }
    }

    suspend fun getProductByIdRemote(id: Int): Product {
        return RetrofitInstance.api.getProductById(id)
    }

    // ---------------- FAVORITES ----------------

    fun getFavorites() = dao.getAllFavorites()


    suspend fun toggleFavorite(product: Product) {
        val fav = FavoriteProduct(
            id = product.id,
            title = product.title,
            price = product.price,
            thumbnail = product.thumbnail
        )

        val exists = dao.isFavorite(product.id)

        if (exists) {
            dao.deleteFavorite(fav)
        } else {
            dao.insertFavorite(fav)
        }
    }

    suspend fun deleteFavorite(item: FavoriteProduct) {
        dao.deleteFavorite(item)
    }
}