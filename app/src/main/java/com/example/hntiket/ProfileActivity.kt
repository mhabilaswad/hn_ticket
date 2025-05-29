package com.example.hntiket

import android.content.Context
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProfileActivity : AppCompatActivity() {

    private lateinit var dbHelper: TicketDatabaseHelper
    private lateinit var adapter: TicketAdapter
    private lateinit var ticketRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)  // Sesuaikan nama layout

        // Inisialisasi database helper
        dbHelper = TicketDatabaseHelper(this)

        ticketRecyclerView = findViewById(R.id.ticketRecyclerView)
        ticketRecyclerView.layoutManager = LinearLayoutManager(this)

        loadTickets()

        val buttonBack = findViewById<ImageView>(R.id.buttonBack)
        buttonBack.setOnClickListener {
            finish() // kembali ke halaman sebelumnya
        }
    }

    private fun loadTickets() {
        val tickets = dbHelper.getAllTickets().toMutableList()  // Kita buat getAllTickets nanti di DBHelper
        adapter = TicketAdapter(tickets) { ticket ->
            // Callback saat tombol delete diklik
            val success = dbHelper.deleteTicketById(ticket.id)
            if (success) {
                Toast.makeText(this, "Ticket deleted", Toast.LENGTH_SHORT).show()
                adapter.removeTicket(ticket)
            } else {
                Toast.makeText(this, "Failed to delete ticket", Toast.LENGTH_SHORT).show()
            }
        }
        ticketRecyclerView.adapter = adapter
    }
}


