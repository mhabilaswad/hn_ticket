package com.example.hntiket

import android.annotation.SuppressLint
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import android.database.Cursor
import com.google.firebase.firestore.auth.User

class UserDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "users.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_USERS = "users"
        const val COLUMN_ID = "id"
        const val COLUMN_FULLNAME = "fullname"
        const val COLUMN_PHONE = "phone"
        const val COLUMN_PASSWORD = "password"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_USERS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_FULLNAME TEXT NOT NULL,
                $COLUMN_PHONE TEXT NOT NULL UNIQUE,
                $COLUMN_PASSWORD TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    // Fungsi untuk insert user baru
    fun insertUser(fullName: String, phone: String, password: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_FULLNAME, fullName)
            put(COLUMN_PHONE, phone)
            put(COLUMN_PASSWORD, password)
        }
        val result = db.insert(TABLE_USERS, null, values)
        db.close()
        return result != -1L
    }

    // Fungsi untuk cek apakah user dengan nomor hp dan password ada (login)
    fun checkUser(phone: String, password: String): Boolean {
        val db = readableDatabase
        val cursor: Cursor = db.query(
            TABLE_USERS,
            arrayOf(COLUMN_ID),
            "$COLUMN_PHONE = ? AND $COLUMN_PASSWORD = ?",
            arrayOf(phone, password),
            null, null, null
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    // Bisa tambah fungsi cek nomor telepon sudah terdaftar apa belum
    fun isPhoneExists(phone: String): Boolean {
        val db = readableDatabase
        val cursor: Cursor = db.query(
            TABLE_USERS,
            arrayOf(COLUMN_ID),
            "$COLUMN_PHONE = ?",
            arrayOf(phone),
            null, null, null
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    @SuppressLint("RestrictedApi")
    fun getUserByPhoneAndPassword(phone: String, password: String): User? {
        val db = readableDatabase
        val cursor = db.query(
            "users",
            arrayOf("name", "phone"),
            "phone = ? AND password = ?",
            arrayOf(phone, password),
            null, null, null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
            val phoneResult = cursor.getString(cursor.getColumnIndexOrThrow("phone"))
            user = User(name)
        }

        cursor.close()
        return user
    }

}