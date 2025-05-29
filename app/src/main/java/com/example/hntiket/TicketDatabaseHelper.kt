package com.example.hntiket

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class TicketDatabaseHelper(context: Context) : SQLiteOpenHelper(context, "tickets.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE tickets (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                phone TEXT,
                title TEXT,
                created_at DATETIME DEFAULT CURRENT_TIMESTAMP
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS tickets")
        onCreate(db)
    }

    fun insertTicket(name: String, phone: String, title: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("phone", phone)
            put("title", title)
        }
        return db.insert("tickets", null, values) != -1L
    }

    fun deleteTicketById(id: Int): Boolean {
        val db = writableDatabase
        val deletedRows = db.delete("tickets", "id = ?", arrayOf(id.toString()))
        return deletedRows > 0
    }

    fun getAllTickets(): List<Ticket> {
        val tickets = mutableListOf<Ticket>()
        val db = readableDatabase
        val cursor = db.query(
            "tickets",
            arrayOf("id", "name", "phone", "title", "created_at"),
            null, null, null, null,
            "created_at DESC"
        )

        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow("id"))
                val name = getString(getColumnIndexOrThrow("name"))
                val phone = getString(getColumnIndexOrThrow("phone"))
                val title = getString(getColumnIndexOrThrow("title"))
                val createdAt = getString(getColumnIndexOrThrow("created_at"))

                tickets.add(Ticket(id, name, phone, title, createdAt))
            }
        }
        cursor.close()
        return tickets
    }
}