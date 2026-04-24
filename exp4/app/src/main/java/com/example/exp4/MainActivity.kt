package com.example.exp4

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var count = 0

    lateinit var button: Button
    lateinit var txtCounter: TextView
    lateinit var txtGesture: TextView
    lateinit var gestureDetector: GestureDetector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        button = findViewById(R.id.btnClick)
        txtCounter = findViewById(R.id.txtCounter)
        txtGesture = findViewById(R.id.txtGesture)

        // 🔹 Button Event (Counter)
        button.setOnClickListener {
            count++
            txtCounter.text = "Count: $count"
        }

        // 🔹 Gesture Detector
        gestureDetector = GestureDetector(this, GestureListener())
    }

    // 🔹 Pass touch events to GestureDetector
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        event?.let {
            gestureDetector.onTouchEvent(it)
        }
        return super.onTouchEvent(event)
    }

    // 🔹 Gesture Class
    inner class GestureListener : GestureDetector.SimpleOnGestureListener() {

        override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
            txtGesture.text = "Single Tap Detected"
            return true
        }

        override fun onDoubleTap(e: MotionEvent): Boolean {
            txtGesture.text = "Double Tap Detected"
            return true
        }

        override fun onLongPress(e: MotionEvent) {
            txtGesture.text = "Long Press Detected"
        }

        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float
        ): Boolean {

            if (e1 != null) {
                val diffX = e2.x - e1.x

                if (diffX > 0) {
                    txtGesture.text = "Swiped Right ➡️"
                } else {
                    txtGesture.text = "Swiped Left ⬅️"
                }
            }
            return true
        }
    }
}