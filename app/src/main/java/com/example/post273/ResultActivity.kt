package com.example.post273

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.postest3.R

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvFullName = findViewById<TextView>(R.id.tvFullName)
        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val tvAge = findViewById<TextView>(R.id.tvAge)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvGender = findViewById<TextView>(R.id.tvGender)

        val fullName = intent.getStringExtra("fullName") ?: "-"
        val username = intent.getStringExtra("username") ?: "-"
        val age = intent.getStringExtra("age") ?: "-"
        val email = intent.getStringExtra("email") ?: "-"
        val gender = intent.getStringExtra("gender") ?: "-"

        tvFullName.text = "Full Name: $fullName"
        tvUsername.text = "Username: $username"
        tvAge.text = "Age: $age"
        tvEmail.text = "Email: $email"
        tvGender.text = "Gender: $gender"
    }
}
