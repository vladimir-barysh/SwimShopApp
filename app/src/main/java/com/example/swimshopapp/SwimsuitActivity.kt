package com.example.swimshopapp

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.swimshopapp.model.Product
import com.example.swimshopapp.network.ApiService
import kotlinx.coroutines.launch
import retrofit2.HttpException

class SwimsuitActivity : ComponentActivity() {

    private lateinit var nameText: TextView
    private lateinit var priceText: TextView
    private lateinit var descrText: TextView
    private lateinit var descr2Text: TextView
    private lateinit var materialText: TextView
    private lateinit var sizesContainer: LinearLayout
    private lateinit var buyButton: Button
    private lateinit var favButton: Button
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_swimsuit)

        nameText = findViewById(R.id.swimsuitName)
        priceText = findViewById(R.id.swimsuitPrice)
        descrText = findViewById(R.id.swimsuitDescription)
        descr2Text = findViewById(R.id.swimsuitDescription2)
        materialText = findViewById(R.id.swimsuitMaterial)
        sizesContainer = findViewById(R.id.sizesContainer)
        buyButton = findViewById(R.id.buyButton)
        favButton = findViewById(R.id.favButton)
        backButton = findViewById(R.id.backButton)

        val productId = intent.getLongExtra("productId", -1L)
        if (productId == -1L) {
            Toast.makeText(this, "Не передан id товара", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        // Загружаем товар
        lifecycleScope.launch {
            try {
                val product: Product = ApiService.productApi.getProductById(productId)
                bindProduct(product)
            } catch (e: HttpException) {
                val code = e.code()
                val errorBody = e.response()?.errorBody()?.string()
                e.printStackTrace()
                Toast.makeText(
                    this@SwimsuitActivity,
                    "HTTP ошибка: $code",
                    Toast.LENGTH_LONG
                ).show()
                // можно ещё вывести errorBody в лог
                android.util.Log.e("SWIM", "HTTP $code: $errorBody")
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@SwimsuitActivity,
                    "Ошибка: ${e.javaClass.simpleName}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        buyButton.setOnClickListener {
            Toast.makeText(this, "Заглушка: покупка купальника", Toast.LENGTH_SHORT).show()
        }

        favButton.setOnClickListener {
            Toast.makeText(this, "Заглушка: избранное", Toast.LENGTH_SHORT).show()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun bindProduct(product: Product) {
        nameText.text = product.name
        priceText.text = "${product.price.toInt()} ₽"

        // description может быть null
        descrText.text = product.description ?: "Описание временно недоступно"
        descr2Text.text = ""
        materialText.text = "Материал: 100% полиэстер"

        // размеры
        sizesContainer.removeAllViews()

        val allSizes = listOf("XS", "S", "M", "L", "XL")
        val availableSizes = mutableListOf<String>()

        // если в Product может не быть swimsuitSize
        product.swimsuitSize?.size?.let {
            availableSizes.add(it)
        }

        allSizes.forEach { size ->
            val tv = TextView(this).apply {
                text = size
                textSize = 14f
                setPadding(20, 10, 20, 10)

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(8, 0, 8, 0)
                layoutParams = params

                if (availableSizes.contains(size)) {
                    setBackgroundColor(
                        ContextCompat.getColor(
                            this@SwimsuitActivity,
                            android.R.color.holo_blue_light
                        )
                    )
                    setTextColor(
                        ContextCompat.getColor(
                            this@SwimsuitActivity,
                            android.R.color.white
                        )
                    )
                } else {
                    setBackgroundColor(
                        ContextCompat.getColor(
                            this@SwimsuitActivity,
                            android.R.color.darker_gray
                        )
                    )
                    setTextColor(
                        ContextCompat.getColor(
                            this@SwimsuitActivity,
                            android.R.color.white
                        )
                    )
                    alpha = 0.5f
                }
            }
            sizesContainer.addView(tv)
        }
    }
}
