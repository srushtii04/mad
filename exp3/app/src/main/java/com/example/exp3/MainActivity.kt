package com.example.exp3


import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import com.example.exp3.R


class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val button = findViewById<Button>(R.id.btnGoSecond)


        button.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)


            Toast.makeText(this, "Navigating to Second Page", Toast.LENGTH_SHORT).show()
        }


        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentOne())
                .commit()
        }
    }
}
