package com.example.classic21.model

/**
 * Represents a single playing card.
 * Rank: A, 2-10, J, Q, K
 * Suit: hearts, diamonds, clubs, spades (Unicode symbols)
 */
data class Card(
    val rank: String,
    val suit: String
) {
    /** Face value for Blackjack (Ace counted as 11 here; soft total handled by engine). */
    fun baseValue(): Int = when (rank) {
        "A" -> 11
        "K", "Q", "J" -> 10
        else -> rank.toInt()
    }

    fun isAce(): Boolean = rank == "A"

    fun isRed(): Boolean = suit == "♥" || suit == "♦"

    /** Short display e.g. "A♥" or "10♠" */
    fun label(): String = "$rank$suit"

    companion object {
        val SUITS = listOf("♥", "♦", "♣", "♠")
        val RANKS = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

        /** Build a standard 52-card deck (unshuffled). */
        fun standardDeck(): MutableList<Card> {
            val deck = mutableListOf<Card>()
            for (suit in SUITS) {
                for (rank in RANKS) {
                    deck.add(Card(rank, suit))
                }
            }
            return deck
        }
    }
}
