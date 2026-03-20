package com.example.schulte

import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.GridLayout
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var current = 1
    private var startTime = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val grid = GridLayout(this)
        grid.columnCount = 5
        grid.rowCount = 5
        setContentView(grid)

        val numbers = (1..25).shuffled(Random)

        startTime = SystemClock.elapsedRealtime()

        numbers.forEach { num ->
            val btn = Button(this)
            btn.text = num.toString()

            btn.setOnClickListener {
                if (num == current) {
                    btn.isEnabled = false
                    current++

                    if (current > 25) {
                        val time = (SystemClock.elapsedRealtime() - startTime) / 1000.0
                        title = "Время: $time сек"
                    }
                }
            }

            grid.addView(btn)
        }
    }
}