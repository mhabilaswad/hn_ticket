package com.example.hntiket

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.app.AlertDialog
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.view.MenuInflater
import android.widget.PopupMenu
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.*

class BookingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        val buttonBack = findViewById<ImageView>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }

        // Ambil data dari intent
        val imageResId = intent.getIntExtra("imageResId", R.drawable.placeholder)
        val title = intent.getStringExtra("title") ?: "No Title"

        // Ambil view dari layout
        val imageView = findViewById<ImageView>(R.id.bookingImage)
        val titleView = findViewById<TextView>(R.id.bookingEventTitle)
        val fullNameInput = findViewById<EditText>(R.id.inputFullName)
        val phoneInput = findViewById<EditText>(R.id.inputPhone)
        val btnBuyTicket = findViewById<Button>(R.id.btnBuyTicket)

        // Tampilkan data ke layout
        imageView.setImageResource(imageResId)
        titleView.text = title

        // Simulasi data session user (nanti kamu bisa pakai sharedPreferences atau SessionManager)
        val sharedPreferences = getSharedPreferences("user_session", Context.MODE_PRIVATE)
        val name = sharedPreferences.getString("name", "") ?: ""
        val phone = sharedPreferences.getString("phone", "") ?: ""


        fullNameInput.setText(name)
        phoneInput.setText(phone)

        titleView.text = title

        val dbHelper = TicketDatabaseHelper(this)

        btnBuyTicket.setOnClickListener {
            val inputName = fullNameInput.text.toString().trim()
            val inputPhone = phoneInput.text.toString().trim()
            val inputTitle = titleView.text.toString()

            if (inputName.isEmpty() || inputPhone.isEmpty()) {
                Toast.makeText(this, "Nama dan Nomor Telepon harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val success = dbHelper.insertTicket(inputName, inputPhone, inputTitle)

            if (success) {
                val twoHoursLater = Calendar.getInstance().apply {
                    add(Calendar.HOUR_OF_DAY, 2)
                }
                val formatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                val deadline = formatter.format(twoHoursLater.time)

                AlertDialog.Builder(this)
                    .setTitle("Ticket Booking Successfully")
                    .setMessage("Please pay before $deadline")
                    .setPositiveButton("OK") { dialog, _ ->
                        dialog.dismiss()
                        // Pindah ke HomeActivity
                        val intent = Intent(this, HomeActivity::class.java)
                        startActivity(intent)
                        finish()  // Mengakhiri activity saat ini agar tidak kembali ke sini saat back
                    }
                    .show()

            } else {
                Toast.makeText(this, "Gagal booking tiket", Toast.LENGTH_SHORT).show()
            }
        }


        val methodBCA = findViewById<LinearLayout>(R.id.methodBCA)
        val methodBNI = findViewById<LinearLayout>(R.id.methodBNI)
// ... tambah untuk bank lain

        val imgBCA = findViewById<ImageView>(R.id.imgBCA)
        val imgBNI = findViewById<ImageView>(R.id.imgBNI)
// ... tambah untuk bank lain

        // Fungsi bantu untuk tutup semua method bayar
        fun closeAllMethods() {
            methodBCA.visibility = View.GONE
            methodBNI.visibility = View.GONE
            // tutup lainnya juga
        }

        var openedMethod: LinearLayout? = null

        imgBCA.setOnClickListener {
            if (openedMethod == methodBCA) {
                methodBCA.visibility = View.GONE
                openedMethod = null
            } else {
                closeAllMethods()
                methodBCA.visibility = View.VISIBLE
                openedMethod = methodBCA
            }
        }

        imgBNI.setOnClickListener {
            if (openedMethod == methodBNI) {
                methodBNI.visibility = View.GONE
                openedMethod = null
            } else {
                closeAllMethods()
                methodBNI.visibility = View.VISIBLE
                openedMethod = methodBNI
            }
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