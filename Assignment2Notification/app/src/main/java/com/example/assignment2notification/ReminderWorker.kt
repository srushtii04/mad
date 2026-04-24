package com.example.assignment2notification

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters

class ReminderWorker(context: Context, params: WorkerParameters)
    : Worker(context, params) {

    override fun doWork(): Result {
        val task = inputData.getString("task") ?: "Reminder"

        showNotification(task)

        return Result.success()
    }

    private fun showNotification(task: String) {
        val builder = NotificationCompat.Builder(applicationContext, "reminder_channel")
            .setContentTitle("Reminder")
            .setContentText(task)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        val manager = applicationContext
            .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        manager.notify(System.currentTimeMillis().toInt(), builder.build())
    }
}