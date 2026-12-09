package com.example.glowup.network

import com.example.glowup.model.ProductResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("products/category/beauty")
    suspend fun getBeautyProducts(): Response<ProductResponse>

    @GET("products/category/fragrances")
    suspend fun getFragrances(): Response<ProductResponse>
}