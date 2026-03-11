package com.example.digitalcafe

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailField = findViewById<EditText>(R.id.emailEditText)
        val passwordField = findViewById<EditText>(R.id.passwordEditText)
        val validateButton = findViewById<Button>(R.id.validateButton)

        validateButton.setOnClickListener {

            val email = emailField.text.toString()
            val password = passwordField.text.toString()


            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || !email.endsWith(".edu")) {
                Toast.makeText(this, "Enter a valid college email ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val passwordPattern =
                Regex("^(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#\$%^&*(),.?\":{}|<>]).{12,}$")

            if (!passwordPattern.matches(password)) {
                Toast.makeText(
                    this,
                    "Password must have 12 characters, 1 uppercase, 1 number and 1 special symbol",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
        }
    }
}