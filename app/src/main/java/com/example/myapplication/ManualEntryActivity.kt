package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ManualEntryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manual_entry)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        findViewById<Button>(R.id.btnSaveMeal).setOnClickListener {
            Toast.makeText(this, "Saved (placeholder)", Toast.LENGTH_SHORT).show()
            finish() // back to Home
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
