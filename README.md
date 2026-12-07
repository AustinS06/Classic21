# 21 Classic — Final Implementation

COMP3074 Mobile Application Development I

## Features (complete)
- Single-player Blackjack vs dealer
- Hit / Stand / New Hand
- Correct hand totals including soft Aces
- Dealer hits ≤16, stands ≥17
- Win / lose / push / bust with color-coded results
- Win/loss history via SharedPreferences (`ScoreRepository`)
- Reset stats with confirmation
- How to Play (rules) screen
- About screen (team names)
- Shared styles for consistent UI

## Screens
1. Home — Play, How to Play, About, scores, Reset
2. Game — full round + persistent scores
3. Rules — tutorial text
4. About — team attribution

## Architecture
- `model/Card.kt` — card data
- `game/BlackjackEngine.kt` — pure rules (no Android UI)
- `data/ScoreRepository.kt` — local storage
- Activities wire UI to engine + repository

## Build
Open this folder in Android Studio, Sync, Run (minSdk 24).
