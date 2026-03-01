package com.example.lab2artspace

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var textViewTitle: TextView
    private lateinit var textViewAuthor: TextView
    private lateinit var buttonPrev: Button
    private lateinit var buttonNext: Button

    private var currentIndex = 0

    private val imageIds = listOf(
        R.drawable.art1,
        R.drawable.art2,
        R.drawable.art3,
        R.drawable.art4,
        R.drawable.art5
    )

    private lateinit var titles: Array<String>
    private lateinit var authors: Array<String>
    private lateinit var years: Array<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageViewArt)
        textViewTitle = findViewById(R.id.textViewTitle)
        textViewAuthor = findViewById(R.id.textViewAuthor)
        buttonPrev = findViewById(R.id.buttonPrev)
        buttonNext = findViewById(R.id.buttonNext)

        titles = resources.getStringArray(R.array.art_titles)
        authors = resources.getStringArray(R.array.art_authors)
        years = resources.getStringArray(R.array.art_years)

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt("currentIndex", 0)
        }

        buttonPrev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateDisplay()
            }
        }

        buttonNext.setOnClickListener {
            if (currentIndex < imageIds.size - 1) {
                currentIndex++
                updateDisplay()
            }
        }

        updateDisplay()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentIndex", currentIndex)
    }

    private fun updateDisplay() {
        imageView.setImageResource(imageIds[currentIndex])

        textViewTitle.text = titles[currentIndex]
        textViewAuthor.text = "${authors[currentIndex]}, ${years[currentIndex]}"

        val contentDescription = getString(R.string.image_description, titles[currentIndex])
        imageView.contentDescription = contentDescription

        buttonPrev.isEnabled = currentIndex > 0
        buttonNext.isEnabled = currentIndex < imageIds.size - 1
    }
}