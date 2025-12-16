package com.example.lab_week_13

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvOverview = findViewById<TextView>(R.id.tvOverview)
        val imgPoster = findViewById<ImageView>(R.id.imgPoster)

        tvTitle.text = intent.getStringExtra("TITLE") ?: ""
        tvOverview.text = intent.getStringExtra("OVERVIEW") ?: ""

        // ⛔ SENGAJA TIDAK LOAD GAMBAR DULU
        // Ini untuk menghindari bug compiler (FIR + Coil)
        // imgPoster akan tetap ada sebagai placeholder
    }
}
