package com.example.tugasinterview

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.google.android.material.snackbar.Snackbar
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class DetailActivity : AppCompatActivity() {

    private lateinit var imgBack: ImageView
    private lateinit var imgProduct: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvDesc: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        imgBack = findViewById(R.id.btnBack)
        imgProduct = findViewById(R.id.detailImg)
        tvTitle = findViewById(R.id.detailTitle)
        tvPrice = findViewById(R.id.detailPrice)
        tvDesc = findViewById(R.id.detailDesc)

        imgBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val id = intent.getIntExtra("product_id", -1)
        if (id != -1) {
            loadProductDetail(id)
        } else {
            Snackbar.make(imgProduct, "ID produk tidak valid", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun loadProductDetail(id: Int) {
        lifecycleScope.launch {
            try {
                val product = RetrofitClient.api.getProductDetail(id)
                tvTitle.text = product.title
                tvPrice.text = "$ ${product.price}"
                tvDesc.text = product.description ?: "Tidak ada deskripsi"

                Glide.with(this@DetailActivity)
                    .load(product.image)
                    .fitCenter()
                    .into(imgProduct)
            } catch (e: Exception) {
                Snackbar.make(imgProduct, "Gagal memuat detail", Snackbar.LENGTH_SHORT).show()
            }
        }
    }
}
