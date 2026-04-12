# NLLearn - Dutch Language Learning App

Android app for learning Dutch (Nederlands), specifically designed for Inburgeringsexamen (A2 level) and KNM preparation.

## Features

- **1000+ Dutch words** organized in 19 themed categories (greetings, numbers, family, food, transport, work, government, etc.)
- **Spaced Repetition** - Leitner box system (intervals: 1, 3, 7, 14, 30 days)
- **Flashcards** - visual word cards with Dutch-Russian translations
- **Pronunciation Coach** - native Dutch TTS (text-to-speech) at 0.85x speed
- **Dutch Phonetics** - pronunciation rules and patterns
- **Writing Practice** - typing exercises
- **Dialogues** - conversational practice scenarios
- **KNM Quiz** - Kennis van de Nederlandse Maatschappij test preparation
- **AI Tutor "Gosha"** - chat-based Dutch teacher powered by Groq Llama 3.3 70B
- **Progress Tracking** - daily stats, streaks, learned words count
- **Offline Support** - all words and exercises work without internet

## Screenshots

The app includes: Home screen with daily stats, Flashcard mode, Vocabulary browser, Exercise mode, KNM quiz, AI chat, Progress tracker, and Settings.

## Tech Stack

- **Kotlin** + Jetpack (Fragments, Navigation, ViewBinding)
- **Room Database** - persistent word progress storage
- **Android TTS** - native Dutch pronunciation
- **Groq API** - Llama 3.3 70B for AI tutor
- **Spaced Repetition** - custom Leitner algorithm
- **Material Design** - modern Android UI

## Setup

1. Clone the repository
2. Open in Android Studio
3. Set Groq API key in `GoshaFragment.kt` for AI tutor (optional)
4. Build and run on Android device (API 26+)

## Word Categories

Greetings, Numbers, Time & Date, Family, Body & Health, Food, Shopping, Transport, Work, Home, City, School, Government, Society, Weather, Colors, Emotions, Verbs, Adjectives

## Target Audience

- Immigrants preparing for Dutch Inburgeringsexamen (A2)
- Anyone learning Dutch from scratch (RU/UA speakers)
- KNM exam preparation

## License

MIT
