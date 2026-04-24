package com.example.assignment2notification

import android.app.*
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.work.*
import java.util.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var etTask: EditText
    private lateinit var btnTime: Button
    private lateinit var btnSet: Button
    private lateinit var tvTime: TextView
    private var calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etTask = findViewById(R.id.etTask)
        btnTime = findViewById(R.id.btnTime)
        btnSet = findViewById(R.id.btnSet)
        tvTime = findViewById(R.id.tvTime)

        createChannel()

        // Select Time
        btnTime.setOnClickListener {
            val now = Calendar.getInstance()

            TimePickerDialog(this, { _, hour, minute ->

                calendar.set(Calendar.HOUR_OF_DAY, hour)
                calendar.set(Calendar.MINUTE, minute)

                // Format time (12-hour format with AM/PM)
                val amPm = if (hour >= 12) "PM" else "AM"
                val formattedHour = if (hour > 12) hour - 12 else if (hour == 0) 12 else hour

                val timeText = String.format("%02d:%02d %s", formattedHour, minute, amPm)

                // Show selected time
                tvTime.text = "Selected Time: $timeText"

            }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false).show()
        }

        // Set Reminder
        btnSet.setOnClickListener {
            val task = etTask.text.toString()

            if (task.isEmpty()) {
                Toast.makeText(this, "Enter task", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val delay = calendar.timeInMillis - System.currentTimeMillis()

            if (delay <= 0) {
                Toast.makeText(this, "Select future time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val data = workDataOf("task" to task)

            val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
                .setInputData(data)
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .build()

            WorkManager.getInstance(this).enqueue(workRequest)

            Toast.makeText(this, "Reminder Set!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createChannel() {

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                "reminder_channel",
                "Reminder Channel",
                NotificationManager.IMPORTANCE_HIGH
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}