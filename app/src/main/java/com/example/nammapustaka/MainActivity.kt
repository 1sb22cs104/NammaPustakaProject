package com.example.nammapustaka

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val exploreButton = findViewById<Button>(R.id.btnExplore)

        val book1 = findViewById<TextView>(R.id.book1)
        val book2 = findViewById<TextView>(R.id.book2)
        val book3 = findViewById<TextView>(R.id.book3)
        val book4 = findViewById<TextView>(R.id.book4)
        val book5 = findViewById<TextView>(R.id.book5)
        val book6 = findViewById<TextView>(R.id.book6)

        exploreButton.setOnClickListener {
            Toast.makeText(this, "Opening Book Library...", Toast.LENGTH_SHORT).show()
        }

        book1.setOnClickListener {
            Toast.makeText(this, "Java Basics Opened", Toast.LENGTH_SHORT).show()
        }

        book2.setOnClickListener {
            Toast.makeText(this, "Android Development Opened", Toast.LENGTH_SHORT).show()
        }

        book3.setOnClickListener {
            Toast.makeText(this, "AI Concepts Opened", Toast.LENGTH_SHORT).show()
        }

        book4.setOnClickListener {
            Toast.makeText(this, "Python Programming Opened", Toast.LENGTH_SHORT).show()
        }

        book5.setOnClickListener {
            Toast.makeText(this, "Data Structures Opened", Toast.LENGTH_SHORT).show()
        }

        book6.setOnClickListener {
            Toast.makeText(this, "Machine Learning Opened", Toast.LENGTH_SHORT).show()
        }
    }
}