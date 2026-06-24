# Colour Shape

A fast-paced reaction game for Android. A prompt appears, a colour name or a shape name, and you must tap the correct element on screen before the timer runs out. Wrong taps cost you points. How high can you score in 20 seconds?

[![Get it on Google Play](https://img.shields.io/badge/Google_Play-Available-green?logo=google-play&logoColor=white)](https://play.google.com/store/apps/details?id=com.colourshape.colourshape)
![Downloads](https://img.shields.io/badge/Downloads-100%2B-blue)
![Platform](https://img.shields.io/badge/Platform-Android-lightgrey?logo=android)
![Language](https://img.shields.io/badge/Language-Java-orange?logo=java)

---

## How It Works

Each round lasts 20 seconds. A prompt at the top of the screen tells you to tap a specific colour or shape, for example, "Click on Blue", "Click on the Triangle", or "Click on Red". Three shapes (circle, triangle, square) are displayed in three colours (red, green, yellow) plus one blue background element.

The catch: colours and shapes are deliberately mismatched. A red circle, a green triangle, a yellow square. If the prompt says "Click on Red", you tap the circle, not because it's the right shape, but because it's the right colour. If the prompt says "Click on the Triangle", you tap the triangle regardless of its colour.

- **Correct tap**: +1 point, next prompt appears immediately
- **Wrong tap**: −2 points, same prompt remains
- **Time bonus**: if your score crosses thresholds at the 15s, 10s, and 5s marks, you earn +2 bonus points

The layout shuffles randomly between 6 different spatial arrangements each round, so you cannot rely on position memory.

**High score is saved across sessions.**

---

## Key Features

- **Colour-shape conflict** — the core mechanic forces players to read the prompt carefully rather than pattern-match visually
- **6 randomised layouts** — spatial arrangement changes each round, eliminating positional memory as a strategy
- **Penalty system** — wrong taps cost 2 points, making accuracy as important as speed
- **Time-based bonuses** — rewards consistent performance throughout the round
- **Persistent high score** — stored locally via SharedPreferences
- **Full-screen immersive mode** — no status bar or navigation bar interference during play
- **No ads**

---

## Technical Implementation

Layout randomisation is handled by selecting one of six `setContentView` options from a random integer each `onCreate`, ensuring a different spatial arrangement each session. Prompt generation uses a `Random` object to select from 7 options (3 colours, 3 shapes, 1 background colour) with a check preventing the same prompt from appearing twice consecutively via `prevNum`. The 20-second countdown runs on a background `Thread` with `runOnUiThread` for display updates, with the game ending via a `Timer` scheduled at 20,000ms. High score persistence uses `SharedPreferences` with integer storage.

**Stack:** Java · Android SDK · SharedPreferences · Handler / Timer / Thread · XML layouts · Snackbar

---

## Screenshots

*Add screenshots here showing the game in progress with the prompt visible and the three shapes on screen.*

---

## Installation

Available on the [Google Play Store](https://play.google.com/store/apps/details?id=com.colourshape.colourshape). Requires Android 5.0 (Lollipop) or higher.

To build from source:
```bash
git clone https://github.com/thedemogorgon3/colour-shape
```
Open in Android Studio and run on a device or emulator.
