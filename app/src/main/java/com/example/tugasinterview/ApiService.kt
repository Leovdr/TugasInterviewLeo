package com.example.tugasinterview

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product>

    // Detail produk
    @GET("products/{id}")
    suspend fun getProductDetail(@Path("id") id: Int): Product

    // Semua kategori
    @GET("products/categories")
    suspend fun getCategories(): List<String>

    // Produk per kategori
    @GET("products/category/{category}")
    suspend fun getProductsByCategory(@Path("category") category: String): List<Product>
}
