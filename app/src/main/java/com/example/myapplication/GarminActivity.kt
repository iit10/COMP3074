package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class GarminActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_garmin)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
