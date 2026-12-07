package com.example.classic21

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.classic21.data.ScoreRepository

class MainActivity : AppCompatActivity() {

    private lateinit var tvWins: TextView
    private lateinit var tvLosses: TextView
    private lateinit var scores: ScoreRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        scores = ScoreRepository(this)
        tvWins = findViewById(R.id.tvWins)
        tvLosses = findViewById(R.id.tvLosses)

        findViewById<Button>(R.id.btnPlay).setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }
        findViewById<Button>(R.id.btnRules).setOnClickListener {
            startActivity(Intent(this, RulesActivity::class.java))
        }
        findViewById<Button>(R.id.btnAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
        findViewById<Button>(R.id.btnResetStats).setOnClickListener {
            confirmReset()
        }

        refreshScores()
    }

    override fun onResume() {
        super.onResume()
        refreshScores()
    }

    private fun refreshScores() {
        tvWins.text = getString(R.string.wins_format, scores.getWins())
        tvLosses.text = getString(R.string.losses_format, scores.getLosses())
    }

    private fun confirmReset() {
        AlertDialog.Builder(this)
            .setTitle(R.string.reset_stats)
            .setMessage(R.string.reset_confirm)
            .setPositiveButton(R.string.reset) { _, _ ->
                scores.reset()
                refreshScores()
                Toast.makeText(this, R.string.stats_reset, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
}
