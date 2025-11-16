package com.exemplo.planejadorviagem // Ajuste para o seu pacote

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referências aos componentes
        val etDestino = findViewById<EditText>(R.id.etDestino)
        val btnPlanejar = findViewById<Button>(R.id.btnPlanejar)

        btnPlanejar.setOnClickListener {
            val destino = etDestino.text.toString()

            if (destino.isEmpty()) {
                Toast.makeText(this, "Por favor, digite um destino.", Toast.LENGTH_SHORT).show()
            } else {
                // Intent Explícita em Kotlin
                // Note a sintaxe: DestinoActivity::class.java
                val intent = Intent(this, DestinoActivity::class.java)
                intent.putExtra("CHAVE_DESTINO", destino)
                startActivity(intent)
            }
        }
    }
}