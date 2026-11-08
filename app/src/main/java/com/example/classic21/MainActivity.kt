package com.example.classic21

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvWins: TextView
    private lateinit var tvLosses: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvWins = findViewById(R.id.tvWins)
        tvLosses = findViewById(R.id.tvLosses)
        val btnPlay = findViewById<Button>(R.id.btnPlay)
        val btnRules = findViewById<Button>(R.id.btnRules)
        val btnReset = findViewById<Button>(R.id.btnResetStats)

        updateRecord()

        btnPlay.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }

        btnRules.setOnClickListener {
            startActivity(Intent(this, RulesActivity::class.java))
        }

        btnReset.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Reset Stats")
                .setMessage("Clear all wins and losses?")
                .setPositiveButton("Reset") { _, _ ->
                    getSharedPreferences("blackjack_prefs", Context.MODE_PRIVATE)
                        .edit()
                        .putInt("wins", 0)
                        .putInt("losses", 0)
                        .apply()
                    updateRecord()
                    Toast.makeText(this, "Stats reset", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateRecord()
    }

    private fun updateRecord() {
        val prefs = getSharedPreferences("blackjack_prefs", Context.MODE_PRIVATE)
        tvWins.text = getString(R.string.wins_format, prefs.getInt("wins", 0))
        tvLosses.text = getString(R.string.losses_format, prefs.getInt("losses", 0))
    }
}
