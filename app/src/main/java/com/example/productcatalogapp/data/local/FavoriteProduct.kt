package com.example.productcatalogapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteProduct(
    @PrimaryKey val id: Int,
    val title: String,
    val price: Double,
    val thumbnail: String
)