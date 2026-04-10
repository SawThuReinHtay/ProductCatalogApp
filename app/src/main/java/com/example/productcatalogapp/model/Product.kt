package com.example.productcatalogapp.model

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val stock: Int,
    val price: Double,
    val thumbnail: String,
    val images: List<String>,
    val rating: Double,
    val brand: String?,
    val category: String,
    val discountPercentage: Double? = null,
    val availabilityStatus: String? = null,
    val reviews: List<Review> = emptyList(),
    val sku: String,
    val warrantyInformation: String,
    val shippingInformation: String,
    val returnPolicy: String,
    val minimumOrderQuantity: String,
    val meta: Meta? = null,

)
