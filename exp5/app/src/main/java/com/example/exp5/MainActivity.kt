package com.example.exp5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var pref: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pref = PrefManager(this)

        // If already logged in → go to Home
        if (pref.isLoggedIn()) {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        val editText = findViewById<EditText>(R.id.editUsername)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val username = editText.text.toString()

            if (username.isNotEmpty()) {
                pref.saveUser(username)

                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            } else {
                editText.error = "Enter username"
            }
        }
    }
}