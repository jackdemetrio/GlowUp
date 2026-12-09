package com.example.glowup.repository

import com.example.glowup.mapper.toProduct
import com.example.glowup.model.Product
import com.example.glowup.network.RetrofitClient

class ProductRepository {

    suspend fun getProducts(): List<Product> {

        val beauty = RetrofitClient.api.getBeautyProducts()
        val fragrances = RetrofitClient.api.getFragrances()

        if (!beauty.isSuccessful || !fragrances.isSuccessful) {
            throw Exception("Erro ao carregar produtos")
        }

        val beautyProducts = beauty.body()?.products.orEmpty()
        val fragranceProducts = fragrances.body()?.products.orEmpty()

        return (beautyProducts + fragranceProducts).map {
            it.toProduct()
        }
    }
}