package com.example.classic21

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.classic21.data.ScoreRepository
import com.example.classic21.game.BlackjackEngine
import com.example.classic21.model.Card

class GameActivity : AppCompatActivity() {

    private lateinit var tvDealerCards: TextView
    private lateinit var tvDealerTotal: TextView
    private lateinit var tvPlayerCards: TextView
    private lateinit var tvPlayerTotal: TextView
    private lateinit var tvResult: TextView
    private lateinit var tvWins: TextView
    private lateinit var tvLosses: TextView
    private lateinit var btnHit: Button
    private lateinit var btnStand: Button
    private lateinit var btnNewHand: Button
    private lateinit var btnBackToMenu: Button

    private lateinit var engine: BlackjackEngine
    private lateinit var scores: ScoreRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        engine = BlackjackEngine()
        scores = ScoreRepository(this)

        tvDealerCards = findViewById(R.id.tvDealerCards)
        tvDealerTotal = findViewById(R.id.tvDealerTotal)
        tvPlayerCards = findViewById(R.id.tvPlayerCards)
        tvPlayerTotal = findViewById(R.id.tvPlayerTotal)
        tvResult = findViewById(R.id.tvResult)
        tvWins = findViewById(R.id.tvWins)
        tvLosses = findViewById(R.id.tvLosses)
        btnHit = findViewById(R.id.btnHit)
        btnStand = findViewById(R.id.btnStand)
        btnNewHand = findViewById(R.id.btnNewHand)
        btnBackToMenu = findViewById(R.id.btnBackToMenu)

        btnHit.setOnClickListener { onHit() }
        btnStand.setOnClickListener { onStand() }
        btnNewHand.setOnClickListener { startNewHand() }
        btnBackToMenu.setOnClickListener { finish() }

        refreshScoreLabels()
        startNewHand()
    }

    private fun startNewHand() {
        engine.startRound()
        tvResult.visibility = View.GONE
        btnNewHand.visibility = View.GONE
        setActionButtonsEnabled(true)
        updateUI(hideDealerHole = true)
    }

    private fun onHit() {
        if (!engine.isPlayerTurn()) return
        val stillPlaying = engine.hit()
        updateUI(hideDealerHole = true)
        if (!stillPlaying) {
            finishRound()
        }
    }

    private fun onStand() {
        if (!engine.isPlayerTurn()) return
        engine.stand()
        updateUI(hideDealerHole = false)
        finishRound()
    }

    private fun finishRound() {
        setActionButtonsEnabled(false)
        btnNewHand.visibility = View.VISIBLE
        tvResult.visibility = View.VISIBLE
        tvResult.text = engine.outcomeMessage()

        when {
            engine.isWin() -> {
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.result_green))
                scores.recordWin()
            }
            engine.isLoss() -> {
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.result_red))
                scores.recordLoss()
            }
            else -> {
                tvResult.setTextColor(ContextCompat.getColor(this, R.color.gold))
            }
        }
        refreshScoreLabels()
        updateUI(hideDealerHole = false)
    }

    private fun updateUI(hideDealerHole: Boolean) {
        tvPlayerCards.text = formatHand(engine.getPlayerHand())
        tvPlayerTotal.text = getString(R.string.total_format, engine.playerTotal())

        val dealerCards = engine.getDealerHand()
        if (hideDealerHole && dealerCards.isNotEmpty()) {
            val visible = dealerCards.drop(1)
            val rest = if (visible.isEmpty()) {
                ""
            } else {
                "   " + visible.joinToString("   ") { cardToken(it) }
            }
            tvDealerCards.text = "${cardToken(null)}$rest"
            tvDealerTotal.text = getString(R.string.total_hidden)
        } else {
            tvDealerCards.text = formatHand(dealerCards)
            tvDealerTotal.text = getString(R.string.total_format, engine.dealerTotal())
        }
    }

    private fun formatHand(hand: List<Card>): String =
        hand.joinToString("   ") { cardToken(it) }

    private fun cardToken(card: Card?): String =
        if (card == null) "【 ? 】" else "【 ${card.label()} 】"

    private fun setActionButtonsEnabled(enabled: Boolean) {
        btnHit.isEnabled = enabled
        btnStand.isEnabled = enabled
    }

    private fun refreshScoreLabels() {
        tvWins.text = getString(R.string.wins_format, scores.getWins())
        tvLosses.text = getString(R.string.losses_format, scores.getLosses())
    }
}
