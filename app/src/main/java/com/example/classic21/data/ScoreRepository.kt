package com.example.classic21.data

import android.content.Context

/**
 * Local persistent storage for win/loss history using SharedPreferences.
 */
class ScoreRepository(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getWins(): Int = prefs.getInt(KEY_WINS, 0)

    fun getLosses(): Int = prefs.getInt(KEY_LOSSES, 0)

    fun recordWin() {
        prefs.edit().putInt(KEY_WINS, getWins() + 1).apply()
    }

    fun recordLoss() {
        prefs.edit().putInt(KEY_LOSSES, getLosses() + 1).apply()
    }

    fun reset() {
        prefs.edit()
            .putInt(KEY_WINS, 0)
            .putInt(KEY_LOSSES, 0)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "blackjack_prefs"
        private const val KEY_WINS = "wins"
        private const val KEY_LOSSES = "losses"
    }
}
