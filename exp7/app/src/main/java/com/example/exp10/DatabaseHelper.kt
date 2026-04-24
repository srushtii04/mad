package com.example.exp10

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "RentDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE items (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT,
                price REAL,
                owner TEXT,
                available INTEGER
            )
        """
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS items")
        onCreate(db)
    }

    // INSERT
    fun insertItem(name: String, price: Double, owner: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("price", price)
        values.put("owner", owner)
        values.put("available", 1)

        return db.insert("items", null, values) != -1L
    }

    // READ
    fun getAllItems(): List<String> {
        val list = ArrayList<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM items", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(0)
                val name = cursor.getString(1)
                val price = cursor.getDouble(2)
                val owner = cursor.getString(3)
                val available = cursor.getInt(4)

                val status = if (available == 1) "Available" else "Rented"

                list.add("$id. $name - ₹$price/day\nOwner: $owner\n$status")
            } while (cursor.moveToNext())
        }

        cursor.close()
        return list
    }

    // UPDATE ITEM DETAILS
    fun updateItem(id: Int, name: String, price: Double, owner: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("price", price)
        values.put("owner", owner)

        return db.update("items", values, "id=?", arrayOf(id.toString())) > 0
    }

    // RENT ITEM
    fun rentItem(id: Int): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("available", 0)

        return db.update("items", values, "id=?", arrayOf(id.toString())) > 0
    }

    // DELETE ITEM
    fun deleteItem(id: Int): Boolean {
        val db = writableDatabase
        return db.delete("items", "id=?", arrayOf(id.toString())) > 0
    }
}