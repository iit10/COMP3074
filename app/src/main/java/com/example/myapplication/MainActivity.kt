package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnSignUp: Button
    private lateinit var tvForgot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnSignUp = findViewById(R.id.btnSignUp)
        tvForgot = findViewById(R.id.tvForgot)

        // Login → go to Home (SecondActivity)
        btnLogin.setOnClickListener {
            startActivity(Intent(this@MainActivity, SecondActivity::class.java))
        }

        // Placeholders for now
        btnSignUp.setOnClickListener {
            Toast.makeText(this, "Sign Up (placeholder)", Toast.LENGTH_SHORT).show()
        }
        tvForgot.setOnClickListener {
            Toast.makeText(this, "Forgot Password (placeholder)", Toast.LENGTH_SHORT).show()
        }
    }
}
