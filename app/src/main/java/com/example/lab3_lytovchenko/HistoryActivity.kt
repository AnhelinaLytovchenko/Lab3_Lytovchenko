package com.example.lab3_lytovchenko

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val txtContent = findViewById<TextView>(R.id.txtHistoryContent)
        val btnBack = findViewById<Button>(R.id.btnBack)

        try {
            val fileInputStream = openFileInput("history.txt") //
            val content = fileInputStream.bufferedReader().use { it.readText() }

            if (content.trim().isEmpty()) {
                txtContent.text = "Сховище пусте" //
            } else {
                txtContent.text = content
            }
        } catch (e: Exception) {
            txtContent.text = "Сховище пусте" //
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}