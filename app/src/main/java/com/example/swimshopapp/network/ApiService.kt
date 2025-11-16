package com.example.swimshopapp.network

object ApiService {
    val productApi: ProductApi by lazy {
        ApiClient.retrofit.create(ProductApi::class.java)
    }
}
