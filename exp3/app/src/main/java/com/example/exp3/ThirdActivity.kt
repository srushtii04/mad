package com.example.exp3


import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.exp3.databinding.ActivityThirdBinding
import com.example.exp3.R


class ThirdActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)


        val textView = findViewById<TextView>(R.id.txtDisplay)


        val receivedData = intent.getStringExtra("MESSAGE_KEY")
        textView.text = receivedData


        Toast.makeText(this, "Data Received", Toast.LENGTH_SHORT).show()
    }
}

