package com.example.zgadywanka

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.slider.Slider
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    lateinit var layout: LinearLayout
    lateinit var sliderValue: Slider
    lateinit var startButton: Button

    var buttonList = ArrayList<AppCompatButton>()
    var ansListIndex = ArrayList<Int>()
    var currentIndex = 0

    var buttonCount = 5


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sliderValue = findViewById(R.id.sliderinkton)
        layout = findViewById(R.id.grid)
        startButton = findViewById(R.id.rozpocznij)

        startButton.setOnClickListener {
            startButton.isEnabled = false
            generateSequence(sliderValue.value.toInt())
        }


        for (i in 0 until buttonCount) {
            val element = AppCompatButton(this)
            element.tag = i
            element.setBackgroundColor(getColor(R.color.accent))
            element.setTextColor(getColor(R.color.white))
            element.text = "Przycisk $i"

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            params.topMargin = 8
            params.leftMargin = 10
            params.rightMargin = 10

            element.layoutParams = params

            element.setOnClickListener {
                handleUserClickIndex(i)
            }

            buttonList.add(element)
            layout.addView(element)
        }
    }

    fun generateSequence(len: Int) {
        ansListIndex.clear()
        currentIndex = 0

        buttonList.forEach { it.isEnabled = false }

        val handler = Handler(Looper.getMainLooper())
        var delay = 0L
        val random = Random

        for (i in 1..len) {
            val index = random.nextInt(0, buttonList.size)
            ansListIndex.add(index)

            val button = buttonList[index]

            handler.postDelayed({
                button.setBackgroundColor(Color.RED)

                handler.postDelayed({
                    button.setBackgroundColor(getColor(R.color.accent))
                }, 700)

            }, delay)

            delay += 1000
        }
        buttonList.forEach { it.isEnabled = true }
    }

    fun handleUserClickIndex(clickedIndex: Int) {

        if (ansListIndex.isEmpty() || currentIndex >= ansListIndex.size) return

        val expected = ansListIndex[currentIndex]

        if (clickedIndex != expected) {
            Toast.makeText(this, "PRZEGRALES!!!!", Toast.LENGTH_SHORT).show()
            resetGame()
            return
        }
        currentIndex++
        if (currentIndex == ansListIndex.size) {
            Toast.makeText(this, "WYGRALES!!!!", Toast.LENGTH_SHORT).show()
            resetGame()
        }
    }

    fun resetGame() {
        ansListIndex.clear()
        currentIndex = 0
        startButton.isEnabled = true

        buttonList.forEach { it.isEnabled = true }
        for (element in buttonList) {
            element.setBackgroundColor(getColor(R.color.accent))
        }
    }
}
