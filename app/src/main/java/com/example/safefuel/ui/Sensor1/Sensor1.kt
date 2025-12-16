package com.example.safefuel.ui.sensor1

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.history.HistoryActivity
import com.example.safefuel.ui.usage.UsageActivity

class Sensor1Activity : AppCompatActivity() {

    private lateinit var presenter: Sensor1Contract.Presenter
    private lateinit var spinnerMedium: Spinner
    private lateinit var spinnerTankType: Spinner
    private lateinit var etVolume: EditText

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor1)

        presenter = Sensor1Presenter(this)

        spinnerMedium = findViewById(R.id.spinnerMedium)
        spinnerTankType = findViewById(R.id.spinnerTankType)
        etVolume = findViewById(R.id.etVolume)

        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        val mediumOptions = arrayOf("Petron Gasul", "Solane Gas", "Seagass", "PRYCEGASS")
        val tankTypeOptions = arrayOf("Gas Cylinder Gross Weight", "Gas Cylinder 5kg", "Gas Cylinder 10kg", "Gas Cylinder 15kg")

        val mediumAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, mediumOptions)
        val tankTypeAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tankTypeOptions)

        spinnerMedium.adapter = mediumAdapter
        spinnerTankType.adapter = tankTypeAdapter

        val onDataLoadedHandler: (medium: String?, tankType: String?, volume: String?) -> Unit = { medium, tankType, volume ->

            val mediumPos = mediumAdapter.getPosition(medium ?: "")
            val tankTypePos = tankTypeAdapter.getPosition(tankType ?: "")
            if (mediumPos >= 0) spinnerMedium.setSelection(mediumPos)
            if (tankTypePos >= 0) spinnerTankType.setSelection(tankTypePos)
            etVolume.setText(volume ?: "")
        }

        presenter.loadSavedData(onDataLoadedHandler)

        btnSave.setOnClickListener {
            val medium = spinnerMedium.selectedItem.toString()
            val tankType = spinnerTankType.selectedItem.toString()
            val volume = etVolume.text.toString()

            val onSuccessHandler: (message: String) -> Unit = { message ->
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }

            val onCloseHandler: () -> Unit = {
                finish()
            }

            presenter.saveSensorData(
                medium = medium,
                tankType = tankType,
                volume = volume,
                onSuccess = onSuccessHandler,
                onClose = onCloseHandler
            )
        }

        btnBack.setOnClickListener { finish() }

        findViewById<ImageButton>(R.id.btnDashboard).setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
        findViewById<ImageButton>(R.id.btnUsage).setOnClickListener {
            startActivity(Intent(this, UsageActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
        findViewById<ImageButton>(R.id.btnHistory).setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }
}