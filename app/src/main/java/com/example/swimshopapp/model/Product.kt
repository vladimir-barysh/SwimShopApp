package com.example.swimshopapp.model

data class Product(
    val id: Long,
    val name: String,
    val description: String?,
    val price: Double,
    val quantity: Int,
    val category: Category,
    val swimsuitSize: SwimsuitSize?,
    val finSize: FinSize?
)
