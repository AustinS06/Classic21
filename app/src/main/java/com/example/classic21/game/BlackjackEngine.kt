package com.example.classic21.game

import com.example.classic21.model.Card

/**
 * Pure game logic for Blackjack. No Android dependencies.
 * Handles deck, dealing, hand values (soft Aces), dealer rules, and outcomes.
 */
class BlackjackEngine {

    enum class Outcome {
        PLAYER_WIN,
        DEALER_WIN,
        PUSH,
        PLAYER_BUST,
        DEALER_BUST
    }

    private var deck: MutableList<Card> = mutableListOf()
    private val playerHand = mutableListOf<Card>()
    private val dealerHand = mutableListOf<Card>()
    private var playerTurn = true
    private var finished = false
    private var lastOutcome: Outcome? = null

    fun getPlayerHand(): List<Card> = playerHand.toList()
    fun getDealerHand(): List<Card> = dealerHand.toList()
    fun isPlayerTurn(): Boolean = playerTurn && !finished
    fun isFinished(): Boolean = finished
    fun getLastOutcome(): Outcome? = lastOutcome

    /** Start a new round: shuffle, deal two cards each. */
    fun startRound() {
        deck = Card.standardDeck()
        deck.shuffle()
        playerHand.clear()
        dealerHand.clear()
        playerTurn = true
        finished = false
        lastOutcome = null

        playerHand.add(draw())
        dealerHand.add(draw())
        playerHand.add(draw())
        dealerHand.add(draw())

        // Natural blackjack checks after deal are optional; keep simple for MVP rules
    }

    /** Player hits. Returns true if still in progress; false if bust (round ends). */
    fun hit(): Boolean {
        if (finished || !playerTurn) return false
        playerHand.add(draw())
        if (handValue(playerHand) > 21) {
            finished = true
            playerTurn = false
            lastOutcome = Outcome.PLAYER_BUST
            return false
        }
        return true
    }

    /** Player stands; dealer plays out; outcome is set. */
    fun stand() {
        if (finished || !playerTurn) return
        playerTurn = false
        playDealer()
        resolveOutcome()
        finished = true
    }

    fun playerTotal(): Int = handValue(playerHand)
    fun dealerTotal(): Int = handValue(dealerHand)

    /** Best Blackjack total for a hand (Aces count as 1 or 11). */
    fun handValue(hand: List<Card>): Int {
        var total = hand.sumOf { it.baseValue() }
        var aces = hand.count { it.isAce() }
        while (total > 21 && aces > 0) {
            total -= 10
            aces--
        }
        return total
    }

    private fun playDealer() {
        // Standard rule: hit soft/hard 16 or less, stand on 17+
        while (handValue(dealerHand) < 17) {
            dealerHand.add(draw())
        }
    }

    private fun resolveOutcome() {
        val p = handValue(playerHand)
        val d = handValue(dealerHand)
        lastOutcome = when {
            d > 21 -> Outcome.DEALER_BUST
            p > d -> Outcome.PLAYER_WIN
            p < d -> Outcome.DEALER_WIN
            else -> Outcome.PUSH
        }
    }

    private fun draw(): Card {
        if (deck.isEmpty()) {
            deck = Card.standardDeck()
            deck.shuffle()
        }
        return deck.removeAt(0)
    }

    /** Human-readable result message. */
    fun outcomeMessage(): String = when (lastOutcome) {
        Outcome.PLAYER_WIN -> "You win!"
        Outcome.DEALER_WIN -> "You lose."
        Outcome.PUSH -> "Push!"
        Outcome.PLAYER_BUST -> "Bust! You lose."
        Outcome.DEALER_BUST -> "Dealer busts! You win!"
        null -> ""
    }

    /** True if this outcome should count as a player win for stats. */
    fun isWin(): Boolean =
        lastOutcome == Outcome.PLAYER_WIN || lastOutcome == Outcome.DEALER_BUST

    /** True if this outcome should count as a player loss for stats. */
    fun isLoss(): Boolean =
        lastOutcome == Outcome.DEALER_WIN || lastOutcome == Outcome.PLAYER_BUST
}
