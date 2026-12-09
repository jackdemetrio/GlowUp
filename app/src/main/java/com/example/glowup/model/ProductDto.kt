package com.example.glowup.model

data class ProductDto(
    val id: Int,
    val title: String?,
    val description: String?,
    val category: String?,
    val price: Double?,
    val rating: Double?,
    val brand: String?,
    val thumbnail: String?
)