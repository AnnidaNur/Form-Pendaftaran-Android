package com.example.projectapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val btnKembali = findViewById<Button>(R.id.btnBack)

        val nama = intent.getStringExtra("NAMA_USER")

        tvWelcome.text = "Halo, $nama 💖"

        // tombol kembali
        btnKembali.setOnClickListener {
            finish()
        }
    }
}