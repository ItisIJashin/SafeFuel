package com.example.safefuel

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class Sensor1Activity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor1)

        val spinnerMedium = findViewById<Spinner>(R.id.spinnerMedium)
        val spinnerTankType = findViewById<Spinner>(R.id.spinnerTankType)
        val volume = findViewById<EditText>(R.id.etVolume)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        val mediumOptions = arrayOf("Petron Gasul", "Solane Gas", "Seagass", "PRYCEGASS")
        val tankTypeOptions = arrayOf("Gas Cylinder Gross Weight", "Gas Cylinder 5kg", "Gas Cylinder 10kg", "Gas Cylinder 15kg")

        spinnerMedium.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, mediumOptions)
        spinnerTankType.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tankTypeOptions)

        val sharedPref = getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)
        val savedMedium = sharedPref.getString("fuelType", "")
        val savedTankType = sharedPref.getString("location", "")
        val savedVolume = sharedPref.getString("volume", "")

        if (!savedMedium.isNullOrEmpty()) {
            val pos = (spinnerMedium.adapter as ArrayAdapter<String>).getPosition(savedMedium)
            spinnerMedium.setSelection(pos)
        }

        if (!savedTankType.isNullOrEmpty()) {
            val pos = (spinnerTankType.adapter as ArrayAdapter<String>).getPosition(savedTankType)
            spinnerTankType.setSelection(pos)
        }

        volume.setText(savedVolume)

        btnSave.setOnClickListener {
            val selectedMedium = spinnerMedium.selectedItem.toString()
            val selectedTankType = spinnerTankType.selectedItem.toString()
            val enteredVolume = volume.text.toString()

            val editor = sharedPref.edit()
            editor.putString("fuelType", selectedMedium)
            editor.putString("location", selectedTankType)
            editor.putString("volume", enteredVolume)
            editor.apply()

            Toast.makeText(this, "Sensor updated successfully!", Toast.LENGTH_SHORT).show()

            finish()
        }

        btnBack.setOnClickListener {
            finish()
        }

        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        btnDashboard.setOnClickListener {
            val intent = Intent(this, Dashboard::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        btnUsage.setOnClickListener {
            val intent = Intent(this, UsageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }
    }
}

