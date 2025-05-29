package com.example.hntiket

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class LandingPageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_landing_page)

        deleteDatabase("users.db")

        val btnExplore: Button = findViewById(R.id.btnExplore)
        btnExplore.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
