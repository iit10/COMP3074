    package com.example.myapplication

    import android.content.Intent
    import android.os.Bundle
    import android.widget.Button
    import androidx.appcompat.app.AppCompatActivity

    class SecondActivity : AppCompatActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_second)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)

            findViewById<Button>(R.id.btnLogMeal).setOnClickListener {
                startActivity(Intent(this, ManualEntryActivity::class.java))
            }
            findViewById<Button>(R.id.btnScanLabel).setOnClickListener {
                startActivity(Intent(this, ScanMealActivity::class.java))
            }
            findViewById<Button>(R.id.btnViewProgress).setOnClickListener {
                startActivity(Intent(this, ProgressActivity::class.java))
            }
            findViewById<Button>(R.id.btnGarmin).setOnClickListener {
                startActivity(Intent(this, GarminActivity::class.java))
            }
        }
        override fun onSupportNavigateUp(): Boolean { finish(); return true }
    }
