package com.example.madhusiri

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        findViewById<MaterialCardView>(R.id.cardHiveMap).setOnClickListener {
            startActivity(Intent(this, MapActivity::class.java))
        }

        findViewById<MaterialButton>(R.id.btnSprayAlert).setOnClickListener {
            sendSprayAlert()
        }

        findViewById<MaterialCardView>(R.id.cardHealthCheck).setOnClickListener {
            startActivity(Intent(this, HealthActivity::class.java))
        }

        findViewById<MaterialCardView>(R.id.cardTips).setOnClickListener {
            startActivity(Intent(this, TipsActivity::class.java))
        }
    }

    private fun sendSprayAlert() {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Confirm Spray Alert")
            .setMessage("Are you sure you want to send a spray alert? Beekeepers within 2km will be notified to close their hives for 4 hours.")
            .setPositiveButton("Send") { _, _ ->
                // Simulate sending alert
                Toast.makeText(this, "Alert Sent Successfully!", Toast.LENGTH_LONG).show()
                // In a real app, you would write to Firebase here
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}