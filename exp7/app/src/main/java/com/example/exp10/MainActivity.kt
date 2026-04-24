package com.example.exp10

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper
    lateinit var listView: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val idField = findViewById<EditText>(R.id.itemId)
        val name = findViewById<EditText>(R.id.itemName)
        val price = findViewById<EditText>(R.id.itemPrice)
        val owner = findViewById<EditText>(R.id.itemOwner)
        val rentId = findViewById<EditText>(R.id.rentId)

        val addBtn = findViewById<Button>(R.id.addItemBtn)
        val viewBtn = findViewById<Button>(R.id.viewItemsBtn)
        val updateBtn = findViewById<Button>(R.id.updateBtn)
        val rentBtn = findViewById<Button>(R.id.rentBtn)
        val deleteBtn = findViewById<Button>(R.id.deleteBtn)

        listView = findViewById(R.id.listView)

        // ADD
        addBtn.setOnClickListener {
            val n = name.text.toString()
            val p = price.text.toString().toDoubleOrNull()
            val o = owner.text.toString()

            if (n.isNotEmpty() && p != null && o.isNotEmpty()) {
                val success = db.insertItem(n, p, o)
                Toast.makeText(this,
                    if (success) "Item Added" else "Error",
                    Toast.LENGTH_SHORT).show()
            }
        }

        // VIEW
        viewBtn.setOnClickListener {
            val list = db.getAllItems()
            val adapter = ArrayAdapter(this,
                android.R.layout.simple_list_item_1, list)
            listView.adapter = adapter
        }

        // UPDATE
        updateBtn.setOnClickListener {
            val id = idField.text.toString().toIntOrNull()
            val n = name.text.toString()
            val p = price.text.toString().toDoubleOrNull()
            val o = owner.text.toString()

            if (id != null && n.isNotEmpty() && p != null && o.isNotEmpty()) {
                val success = db.updateItem(id, n, p, o)
                Toast.makeText(this,
                    if (success) "Item Updated" else "Invalid ID",
                    Toast.LENGTH_SHORT).show()
            }
        }

        // RENT
        rentBtn.setOnClickListener {
            val id = rentId.text.toString().toIntOrNull()

            if (id != null) {
                val success = db.rentItem(id)
                Toast.makeText(this,
                    if (success) "Item Rented" else "Invalid ID",
                    Toast.LENGTH_SHORT).show()
            }
        }

        // DELETE
        deleteBtn.setOnClickListener {
            val id = idField.text.toString().toIntOrNull()

            if (id != null) {
                val success = db.deleteItem(id)
                Toast.makeText(this,
                    if (success) "Item Deleted" else "Invalid ID",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}