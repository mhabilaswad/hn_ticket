package com.example.hntiket

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MovieActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movie) // Pastikan file XML kamu bernama activity_movie.xml

        val buttonBack = findViewById<ImageView>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }

        val imageMain = findViewById<ImageView>(R.id.imageMainMovie)
        val imageBackground = findViewById<ImageView>(R.id.imageBackground)

        // Ambil data dari intent
        val imageResId = intent.getIntExtra("IMAGE_RES_ID", R.drawable.snowwhite)

        // Tampilkan gambar sesuai yang dikirim dari HomeActivity
        imageMain.setImageResource(imageResId)
        imageBackground.setImageResource(imageResId)

        // Gambar Movie
        val image1 = findViewById<ImageView>(R.id.imageMovie1)
        val image2 = findViewById<ImageView>(R.id.imageMovie2)
        val image3 = findViewById<ImageView>(R.id.imageMovie3)

        // Movie Clicks
        image1.setOnClickListener {
            val intent = Intent(this, MovieActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.movie_lilo)
            intent.putExtra("MOVIE_TITLE", "Lilo & Stitch")
            intent.putExtra("MOVIE_DESC", "A story about the friendship between a little girl named Lilo and an alien creature named Stitch who escapes from his home planet. They face various challenges and eventually become a family.")
            startActivity(intent)
        }

        image2.setOnClickListener {
            val intent = Intent(this, MovieActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.movie_spiderman)
            intent.putExtra("MOVIE_TITLE", "The Amazing Spiderman 2")
            intent.putExtra("MOVIE_DESC", "Peter Parker must face a new enemy, Electro, as well as challenges in his relationship with Gwen Stacy, while delving deeper into the mystery behind his parents' disappearance.")
            startActivity(intent)
        }

        image3.setOnClickListener {
            val intent = Intent(this, MovieActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.movie_lalaland)
            intent.putExtra("MOVIE_TITLE", "Lalaland")
            intent.putExtra("MOVIE_DESC", "A jazz pianist and an actress meet and fall in love in Los Angeles while pursuing their individual dreams in the harsh and challenging world of the arts.")
            startActivity(intent)
        }

        val titleView = findViewById<TextView>(R.id.movieTitle)
        val descView = findViewById<TextView>(R.id.movieDescription)

// Ambil data tambahan dari intent
        val movieTitle = intent.getStringExtra("MOVIE_TITLE") ?: "Judul tidak ditemukan"
        val movieDesc = intent.getStringExtra("MOVIE_DESC") ?: "Deskripsi tidak tersedia"

// Tampilkan judul dan deskripsi
        titleView.text = movieTitle
        descView.text = movieDesc

        val btnBuy = findViewById<Button>(R.id.btnBuy)

        btnBuy.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)

            // Kirim data yang diterima dari HomeActivity
            intent.putExtra("imageResId", imageResId)
            intent.putExtra("title", movieTitle)
            intent.putExtra("description", movieDesc)

            startActivity(intent)
        }

        val iconProfile = findViewById<ImageView>(R.id.iconProfile)
        iconProfile.setOnClickListener {
            val popupMenu = PopupMenu(this, it)
            val inflater: MenuInflater = popupMenu.menuInflater
            inflater.inflate(R.menu.popup_profile_menu, popupMenu.menu)

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.menu_profile -> {
                        val intent = Intent(this, ProfileActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    R.id.menu_logout -> {
                        val sharedPreferences = getSharedPreferences("user_session", Context.MODE_PRIVATE)
                        sharedPreferences.edit().clear().apply()

                        val intent = Intent(this, LoginActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        true
                    }
                    else -> false
                }
            }
            popupMenu.show()
        }
    }
}
