package com.example.swimshopapp.network

import com.example.swimshopapp.model.Product
import retrofit2.http.GET
import retrofit2.http.Path

interface ProductApi {

    @GET("api/products")
    suspend fun getProducts(): List<Product>

    @GET("api/products/{id}")
    suspend fun getProductById(@Path("id") id: Long): Product
}
