package com.example.nammapustaka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.emailEditText)
        val password = findViewById<EditText>(R.id.passwordEditText)
        val loginButton = findViewById<Button>(R.id.loginButton)

        loginButton.setOnClickListener {

            if(email.text.toString() == "sneha@gmail.com"
                && password.text.toString() == "1234") {

                Toast.makeText(this,
                    "Login Successful",
                    Toast.LENGTH_SHORT).show()

                startActivity(
                    Intent(this, MainActivity::class.java)
                )

            } else {

                Toast.makeText(this,
                    "Invalid Email or Password",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}