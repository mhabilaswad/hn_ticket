package com.example.hntiket

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import android.view.MenuInflater
import android.widget.PopupMenu

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Gambar Movie
        val image1 = findViewById<ImageView>(R.id.imageMovie1)
        val image2 = findViewById<ImageView>(R.id.imageMovie2)
        val image3 = findViewById<ImageView>(R.id.imageMovie3)

        // Intent untuk Movie
        val movieIntent = Intent(this, MovieActivity::class.java)

        // Intent untuk Event
        val eventIntent = Intent(this, EventActivity::class.java)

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

        val imageEvent1 = findViewById<ImageView>(R.id.imageEvent1)
        val imageEvent2 = findViewById<ImageView>(R.id.imageEvent2)
        val imageEvent3 = findViewById<ImageView>(R.id.imageEvent3)

        imageEvent1.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_bruno)
            intent.putExtra("EVENT_TITLE", "Bruno Mars Live in Jakarta")
            intent.putExtra("EVENT_DESC", "A grand concert by Bruno Mars at GBK, October 20, 2025. Don't miss it!")
            startActivity(intent)
        }

        imageEvent2.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_keshi)
            intent.putExtra("EVENT_TITLE", "Keshi: Hell/Heaven Tour")
            intent.putExtra("EVENT_DESC", "Keshi is coming to Indonesia! Hell/Heaven album tour at ICE BSD, November 30, 2025.")
            startActivity(intent)
        }

        imageEvent3.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_sheila)
            intent.putExtra("EVENT_TITLE", "Sheila On 7 Nostalgia Night")
            intent.putExtra("EVENT_DESC", "A nostalgic night with Sheila On 7 in Jogja. Songs from the 2000s will be performed!")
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