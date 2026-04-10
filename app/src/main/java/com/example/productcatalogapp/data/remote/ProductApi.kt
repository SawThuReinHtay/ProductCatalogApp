package com.example.productcatalogapp.data.remote

import com.example.productcatalogapp.model.Product
import com.example.productcatalogapp.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApi {
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int = 20): ProductResponse

    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Int): Product
}