package com.example.post273

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.postest3.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirm = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val fullName = etFullName.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val age = etAge.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirm = etConfirm.text.toString()

            if (fullName.isEmpty()) { etFullName.error = "Enter name"; return@setOnClickListener }
            if (username.isEmpty()) { etUsername.error = "Enter username"; return@setOnClickListener }
            if (age.isEmpty()) { etAge.error = "Enter age"; return@setOnClickListener }
            if (email.isEmpty()) { etEmail.error = "Enter email"; return@setOnClickListener }
            if (password.isEmpty()) { etPassword.error = "Enter password"; return@setOnClickListener }
            if (password != confirm) { etConfirm.error = "Passwords do not match"; return@setOnClickListener }

            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) findViewById<RadioButton>(selectedGenderId).text.toString() else "Not specified"

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("fullName", fullName)
                putExtra("username", username)
                putExtra("age", age)
                putExtra("email", email)
                putExtra("gender", gender)
            }
            startActivity(intent)
        }
    }
}
