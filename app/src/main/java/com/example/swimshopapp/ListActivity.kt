package com.example.swimshopapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.swimshopapp.network.ApiService
import com.example.swimshopapp.ui.ProductAdapter
import kotlinx.coroutines.launch

import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ListActivity : ComponentActivity() {

    private lateinit var recyclerView: RecyclerView
    private val adapter = ProductAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list)

        recyclerView = findViewById(R.id.productsRecyclerView)
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            try {
                val products = ApiService.productApi.getProducts()
                Log.d("SWIM", "получили ${products.size} товаров")
                Toast.makeText(
                    this@ListActivity,
                    "Получено: ${products.size}",
                    Toast.LENGTH_SHORT
                ).show()

                adapter.submitList(products)
            } catch (e: Exception) {
                Log.e("SWIM", "Ошибка запроса", e)
                Toast.makeText(
                    this@ListActivity,
                    "Ошибка: ${e.javaClass.simpleName}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        findViewById<Button>(R.id.backButton).setOnClickListener{
            finish()
        }
    }
}

