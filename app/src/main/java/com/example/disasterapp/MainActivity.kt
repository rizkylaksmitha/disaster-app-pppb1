package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.helper.widget.Grid
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.GridLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listData = generateDummy()
        val disasterAdapter = DisasterAdapter(listData) { disaster ->
            Toast.makeText(
                this@MainActivity,
                "You click on ${disaster.nameDisaster}",
                Toast.LENGTH_SHORT
            ).show()
        }

        with(binding) {
            rvDisaster.apply {
                adapter = disasterAdapter
                layoutManager = GridLayoutManager(this@MainActivity, 3)
            }
        }
    }

    fun generateDummy(): List<Disaster> {
        return listOf(
            Disaster(nameDisaster = "Tsunami", typeDisaster = "Natural", description = "Yogyakarta"),
            Disaster(nameDisaster = "Volcanic Eruption", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Earthquake", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Flood", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Fire", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Nuclear Accident", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Terrorist Attack", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "War", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Tsunami", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Volcanic Eruption", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Earthquake", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Flood", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Fire", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Nuclear Accident", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Terrorist Attack", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "War", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Tsunami", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Volcanic Eruption", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Earthquake", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Flood", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Fire", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Nuclear Accident", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Terrorist Attack", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "War", typeDisaster = "Man-made"),
            Disaster(nameDisaster = "Tsunami", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Volcanic Eruption", typeDisaster = "Natural"),
            Disaster(nameDisaster = "Earthquake", typeDisaster = "Natural")
        )
    }
}