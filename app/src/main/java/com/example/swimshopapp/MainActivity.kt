package com.example.swimshopapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val swimsuitId = 2L
        findViewById<LinearLayout>(R.id.cardSwimsuit).setOnClickListener {
            val intent = Intent(this, SwimsuitActivity::class.java).apply {
                putExtra("productId", swimsuitId)
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.listButton).setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
        }
    }
}
