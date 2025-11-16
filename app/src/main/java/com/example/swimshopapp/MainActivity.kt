package com.example.swimshopapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.example.swimshopapp.model.Product
import com.example.swimshopapp.network.ApiService
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var cardFins: LinearLayout
    private lateinit var cardSwimsuit: LinearLayout

    private lateinit var finsNameText: TextView
    private lateinit var finsPriceText: TextView
    private lateinit var swimsuitNameText: TextView
    private lateinit var swimsuitPriceText: TextView

    private lateinit var finsImage: ImageView
    private lateinit var swimsuitImage: ImageView
    private lateinit var listButton: Button

    // сюда сохраним найденные с сервера товары
    private var finsProduct: Product? = null
    private var swimsuitProduct: Product? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // находим view из разметки
        cardFins = findViewById(R.id.cardFins)
        cardSwimsuit = findViewById(R.id.cardSwimsuit)

        finsNameText = findViewById(R.id.textFinsName)
        finsPriceText = findViewById(R.id.textFinsPrice)
        swimsuitNameText = findViewById(R.id.textSwimsuitName)
        swimsuitPriceText = findViewById(R.id.textSwimsuitPrice)

        finsImage = findViewById(R.id.imageFins)
        swimsuitImage = findViewById(R.id.imageSwimsuit)
        listButton = findViewById(R.id.listButton)

        // пока данные не пришли, можно показать заглушки
        finsNameText.text = "Ласты (загрузка...)"
        swimsuitNameText.text = "Купальник (загрузка...)"

        // тянем данные с сервера
        loadProductsFromServer()

        // клики
        setupClickListeners()
    }

    private fun loadProductsFromServer() {
        lifecycleScope.launch {
            try {
                val products = ApiService.productApi.getProducts()
                Log.d("SWIM", "Получено товаров: ${products.size}")

                // ищем ласты и купальник по категории
                // в БД у нас были категории: board, fins, swimsuit
                finsProduct = products.find { it.category.name == "fins" }
                swimsuitProduct = products.find { it.category.name == "swimsuit" }

                // обновляем UI для ласт
                finsProduct?.let { product ->
                    finsNameText.text = product.name
                    finsPriceText.text = "${product.price.toInt()} ₽"
                    // картинка остаётся из drawable, только текст/цена меняются
                } ?: run {
                    finsNameText.text = "Ласты не найдены"
                    finsPriceText.text = ""
                }

                // обновляем UI для купальника
                swimsuitProduct?.let { product ->
                    swimsuitNameText.text = product.name
                    swimsuitPriceText.text = "${product.price.toInt()} ₽"
                } ?: run {
                    swimsuitNameText.text = "Купальник не найден"
                    swimsuitPriceText.text = ""
                }

            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(
                    this@MainActivity,
                    "Ошибка загрузки товаров: ${e.javaClass.simpleName}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun setupClickListeners() {
        // по нажатию на купальник открываем экран купальника, если данные пришли
        cardSwimsuit.setOnClickListener {
            val product = swimsuitProduct
            if (product == null) {
                Toast.makeText(this, "Данные о купальнике ещё не загружены", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, SwimsuitActivity::class.java).apply {
                putExtra("productId", product.id) // id из БД
            }
            startActivity(intent)
        }

        // по нажатию на ласты сейчас ничего не делаем, можно тоже сделать отдельную активность
        cardFins.setOnClickListener {
            val product = finsProduct
            if (product == null) {
                Toast.makeText(this, "Данные о ластах ещё не загружены", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Заглушка: экран ласт", Toast.LENGTH_SHORT).show()
            }
        }
        listButton.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
        }
    }
}
