package com.example.exp3


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.exp3.databinding.ActivitySecondBinding
import com.example.exp3.R


class SecondActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)


        val editText = findViewById<EditText>(R.id.editTextData)
        val button = findViewById<Button>(R.id.btnGoThird)


        button.setOnClickListener {


            val message = editText.text.toString()


            val intent = Intent(this, ThirdActivity::class.java)
            intent.putExtra("MESSAGE_KEY", message)
            startActivity(intent)


            Toast.makeText(this, "Sending Data to Third Page", Toast.LENGTH_SHORT).show()
        }
    }
}
