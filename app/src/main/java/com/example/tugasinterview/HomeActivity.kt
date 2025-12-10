package com.example.tugasinterview

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var rvProducts: RecyclerView
    private lateinit var spinnerCategory: Spinner
    private val products = mutableListOf<Product>()
    private val adapter = ProductAdapter(products) { product ->
        // buka detail
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("product_id", product.id)
        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        rvProducts = findViewById(R.id.rvProducts)
        spinnerCategory = findViewById(R.id.spinnerCategory)

        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter

        loadCategories()
        loadProducts() // default semua produk
    }

    private fun loadProducts(category: String? = null) {
        lifecycleScope.launch {
            try {
                val result = if (category == null || category == "All") {
                    RetrofitClient.api.getProducts()
                } else {
                    RetrofitClient.api.getProductsByCategory(category)
                }
                products.clear()
                products.addAll(result)
                adapter.notifyDataSetChanged()
            } catch (e: Exception) {
                Snackbar.make(rvProducts, "Gagal memuat produk", Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            try {
                val apiCategories = RetrofitClient.api.getCategories()
                val categories = mutableListOf("All")
                categories.addAll(apiCategories)

                val spinnerAdapter = ArrayAdapter(
                    this@HomeActivity,
                    android.R.layout.simple_spinner_item,
                    categories
                )
                spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinnerCategory.adapter = spinnerAdapter

                spinnerCategory.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        parent: AdapterView<*>,
                        view: View?,
                        position: Int,
                        id: Long
                    ) {
                        val selected = categories[position]
                        loadProducts(if (selected == "All") null else selected)
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {}
                }
            } catch (e: Exception) {
                Snackbar.make(rvProducts, "Gagal memuat kategori", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}

