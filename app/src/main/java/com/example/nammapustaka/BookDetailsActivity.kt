package com.example.nammapustaka

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BookDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        val bookName = intent.getStringExtra("BOOK_NAME")

        val textView = findViewById<TextView>(R.id.bookDetailsText)
        textView.text = "You selected: $bookName"
    }
}