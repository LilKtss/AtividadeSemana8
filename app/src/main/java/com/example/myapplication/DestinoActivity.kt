package com.exemplo.planejadorviagem // Ajuste para o seu pacote

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class DestinoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_destino)

        val tvCidadeDestino = findViewById<TextView>(R.id.tvCidadeDestino)

        // Recuperar o dado (Usamos o operador ?: para garantir que não seja nulo)
        val cidade = intent.getStringExtra("CHAVE_DESTINO") ?: "Destino Desconhecido"
        tvCidadeDestino.text = cidade

        setupBotoes(cidade)
    }

    private fun setupBotoes(cidade: String) {
        val btnMapa = findViewById<Button>(R.id.btnMapa)
        val btnVoos = findViewById<Button>(R.id.btnVoos)
        val btnFotos = findViewById<Button>(R.id.btnFotos)
        val btnPartilhar = findViewById<Button>(R.id.btnPartilhar)

        // 1. Ver no Mapa
        btnMapa.setOnClickListener {
            // String Template: $cidade insere a variável diretamente na string
            val uri = Uri.parse("geo:0,0?q=$cidade")
            val mapIntent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(mapIntent)
        }

        // 2. Pesquisar Voos
        btnVoos.setOnClickListener {
            val uri = Uri.parse("https://www.google.com/search?q=voos+para+$cidade")
            val browserIntent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(browserIntent)
        }

        // 3. Ver Fotos
        btnFotos.setOnClickListener {
            val uri = Uri.parse("https://www.google.com/search?tbm=isch&q=$cidade")
            val photoIntent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(photoIntent)
        }

        // 4. Partilhar Destino
        btnPartilhar.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Estou a planear uma viagem para $cidade!")
            }
            startActivity(Intent.createChooser(shareIntent, "Partilhar via"))
        }
    }
}