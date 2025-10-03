package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScanMealActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan_meal)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        findViewById<Button>(R.id.btnCapture).setOnClickListener {
            findViewById<TextView>(R.id.tvResult).text =
                "Apple — 95 kcal\nProtein 0.5g | Carbs 25g | Fat 0.3g"
        }
        findViewById<Button>(R.id.btnSave).setOnClickListener {
            // placeholder save
            finish()
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}
