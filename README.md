# IponGoals 🐷💰

**Save Smarter. Level Up Your Peso Goals.**

A gamified personal savings tracker Android app built for everyday **Philippine Peso (`₱`)** savers—designed to turn daily saving into a rewarding habit through challenges, streaks, XP levels, custom goals, and full **English & Filipino** support.

<p align="center">
  <img src="app/src/main/res/drawable/ipongoals_promo_poster_1796324141915.jpg" width="320" alt="IponGoals Promotional Poster" />
</p>

---

## 📖 About This App

Saving money consistently is hard when it feels like a chore. **IponGoals** solves that by transforming your daily *ipon* into a visual, game-like journey. Whether you're saving for a new phone, travel, gaming setup, education, or an emergency fund, IponGoals helps you pick a comfortable pace, stay consistent with daily reminders and streaks, and celebrate every milestone—all stored privately on your device.

---

## ✨ Key Features

- **🎯 Personalized Savings Plan:** Guided onboarding and a 7-step setup questionnaire that builds your starting goal and recommended daily savings pace.
- **🔥 Daily Savings Challenges:** Join structured challenges (`Beginner`, `₱20 Daily`, `₱50 Daily`, `₱100 Daily`) or create your own **Custom Savings Challenge** with pause/resume support and claimable rewards.
- **🏆 Goals & Milestone Celebrations:** Manage multiple Philippine Peso goals across categories (*Smartphone, Gaming Setup, Travel, Education, Bicycle, Personal*) with progress tracking, **Goal Reached** banners, and local notifications.
- **⚡ Streaks, XP & Achievements:** Build daily saving streaks, level up your saver rank, and unlock badges like *Starter Saver*, *Coin Builder*, *Piggy Pro*, and *Ipon Legend*.
- **📊 Daily Savings Log & Analytics:** Log daily deposits in seconds, review your history, and view weekly and overall savings insights.
- **🇵🇭 Bilingual Support (English & Filipino):** Switch seamlessly between **English** and **Filipino** right inside Settings, persisted automatically.
- **🎨 Cosmic Themes & Custom Profile:** Choose between *Cosmic Purple*, *Midnight Ocean*, and *Emerald Vault* themes, and customize your display name and saver avatar.

---

## 🛠️ Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material Design 3
- **Architecture:** MVVM with StateFlow & Kotlin Coroutines
- **Local Persistence:** Room Database (goals, challenges, savings entries, achievements) + Jetpack DataStore (settings, language, theme)
- **Notifications:** Android local notifications for Goal Reached milestones
- **CI/CD:** GitHub Actions workflow (`.github/workflows/release-apk.yml`) for automated signed Release APK builds

---

## 📦 Building the Release APK

This repository includes a GitHub Actions workflow at `.github/workflows/release-apk.yml` that builds and uploads a signed `app-release.apk` artifact automatically on push or manual trigger.

Required GitHub Repository Secrets (**Settings → Secrets and variables → Actions**):
- `KEYSTORE_BASE64` — Base64-encoded `.jks` signing keystore
- `STORE_PASSWORD` — Keystore password
- `KEY_PASSWORD` — Key password

---

## 🙌 Credits

Created and developed by **Jhon Mark Gonzaga** ([@jhonmarkgonzaga143](https://github.com/jhonmarkgonzaga143)).
