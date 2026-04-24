package com.example.exp5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    lateinit var pref: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        pref = PrefManager(this)

        val txtWelcome = findViewById<TextView>(R.id.txtWelcome)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val username = pref.getUsername()
        txtWelcome.text = "Welcome, $username 👋"

        btnLogout.setOnClickListener {
            pref.logout()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}