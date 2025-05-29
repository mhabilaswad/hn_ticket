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

class EventActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event) // Pastikan file XML kamu bernama activity_event.xml

        val buttonBack = findViewById<ImageView>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }

        val imageMain = findViewById<ImageView>(R.id.imageMainEvent)
        val imageBackground = findViewById<ImageView>(R.id.imageBackground)

        val imageResId = intent.getIntExtra("IMAGE_RES_ID", R.drawable.snowwhite)
        val eventTitle = intent.getStringExtra("EVENT_TITLE") ?: "Judul tidak ditemukan"
        val eventDesc = intent.getStringExtra("EVENT_DESC") ?: "Deskripsi tidak tersedia"

        // Tampilkan gambar sesuai yang dikirim dari HomeActivity
        imageMain.setImageResource(imageResId)
        imageBackground.setImageResource(imageResId)

        // Gambar Event
        val image1 = findViewById<ImageView>(R.id.imageEvent1)
        val image2 = findViewById<ImageView>(R.id.imageEvent2)
        val image3 = findViewById<ImageView>(R.id.imageEvent3)

        image1.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_bruno)
            intent.putExtra("EVENT_TITLE", "Bruno Mars Live in Jakarta")
            intent.putExtra("EVENT_DESC", "A grand concert by Bruno Mars at GBK, October 20, 2025. Don't miss it!")
            startActivity(intent)
        }

        image2.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_keshi)
            intent.putExtra("EVENT_TITLE", "Keshi: Hell/Heaven Tour")
            intent.putExtra("EVENT_DESC", "Keshi is coming to Indonesia! Hell/Heaven album tour at ICE BSD, November 30, 2025.")
            startActivity(intent)
        }

        image3.setOnClickListener {
            val intent = Intent(this, EventActivity::class.java)
            intent.putExtra("IMAGE_RES_ID", R.drawable.event_sheila)
            intent.putExtra("EVENT_TITLE", "Sheila On 7 Nostalgia Night")
            intent.putExtra("EVENT_DESC", "A nostalgic night with Sheila On 7 in Jogja. Songs from the 2000s will be performed!")
            startActivity(intent)
        }

        val descView = findViewById<TextView>(R.id.eventDescription)
        val titleView = findViewById<TextView>(R.id.eventTitle)
        descView.text = eventDesc
        titleView.text = eventTitle

        val btnBuy = findViewById<Button>(R.id.btnBuy)
        btnBuy.setOnClickListener {
            val intent = Intent(this, BookingActivity::class.java)

            // Kirim data yang diterima dari HomeActivity
            intent.putExtra("imageResId", imageResId)
            intent.putExtra("title", eventTitle)
            intent.putExtra("description", eventDesc)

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
