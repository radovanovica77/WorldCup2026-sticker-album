# ⚽ Panini WC 2026 — Digital Album

Android application for tracking your Panini World Cup 2026 sticker collection.

## 📱 About

This app helps users digitally track their Panini WC 2026 sticker collection, manage duplicates, and coordinate swaps with friends.

## ✨ Features

- ✅ Track owned stickers for all 48 teams
- 🔄 Duplicate sticker management
- ❌ Missing stickers list
- 📤 Share duplicate/missing lists via messages
- 🔍 Search by player name or sticker code
- 📊 Album completion statistics
- 🔐 Firebase authentication with access control
- 📵 Full offline functionality

## 🛠️ Tech Stack

- **Kotlin** — programming language
- **Jetpack Compose** — UI framework
- **Room Database** — local database
- **Hilt** — dependency injection
- **Firebase Auth** — user authentication
- **Firebase Firestore** — access control and logs
- **MVVM** — architecture pattern
- **Navigation Compose** — in-app navigation

## 🏗️ Architecture
app/
├── data/
│   ├── local/          # Room database, DAOs, entities
│   ├── repository/     # Repositories
│   └── seed/           # Database seeding
├── domain/
│   ├── model/          # Domain models
│   └── usecase/        # Use cases
├── presentation/       # UI screens and ViewModels
├── di/                 # Hilt modules
└── util/               # Utility classes

## 🔐 Authentication

The app uses Firebase Authentication and Firestore for access control:
- Users log in with email/password
- Admin controls who has access to the app
- Every login is logged (email, device, timestamp)

## 📋 Album Data

- **FWC section** — 20 special stickers
- **Coca-Cola section** — 12 special stickers
- **48 teams** in groups A-L — 18 stickers per team

Total: **~992 stickers**

## 🚀 Getting Started

1. Clone the repository
```bash
git clone https://github.com/radovanovica77/WorldCup2026-sticker-album.git
```

2. Open in Android Studio

3. Add your own `google-services.json` from Firebase Console

4. Run the app

> ⚠️ **Note:** `google-services.json` is not included for security reasons. You need to create your own Firebase project.

## 👨‍💻 Author

**Aleksandar Radovanović**  
📧 radovanovica2003@gmail.com

## 📄 License

This project is open source and available under the [MIT License](LICENSE).