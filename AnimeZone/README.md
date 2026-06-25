<div align="center">

# 🎌 AnimeZone

**A beautiful Android app for anime recommendations with Instagram-style story viewing**

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![API](https://img.shields.io/badge/API-24%2B-E91E8C?style=flat)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-blue?style=flat)
![License](https://img.shields.io/badge/License-MIT-green?style=flat)

</div>

---

## ✨ Features

| Feature | Description |
|---|---|
| 📖 **Anime Stories** | Instagram-style story viewer with auto-progress timer and hold-to-pause |
| 🎯 **Recommendations** | Live top anime fetched from MyAnimeList via Jikan API |
| 🔍 **Search** | Real-time search with debounce across all anime |
| 🎬 **Detail View** | Full detail screen with hero poster, stats, genres and synopsis |
| 🌙 **Dark Theme** | Deep dark UI with hot pink accents throughout |
| ⚡ **Shimmer Loading** | Smooth skeleton loading placeholders |
| 🔄 **Pull to Refresh** | Swipe down to reload recommendations |

---

## 📱 Screenshots

> Clone the project, build it, and run it to see the UI in action!

---

## 🏗️ Architecture

```
MVVM (Model · View · ViewModel)
├── UI Layer        Activities, Adapters
├── ViewModel       LiveData + state management
├── Repository      Single source of truth
└── Network         Retrofit + Jikan API (jikan.moe)
```

---

## 🛠️ Tech Stack

- **Language** — Kotlin
- **UI** — XML Layouts + ViewBinding
- **Architecture** — MVVM + LiveData
- **Networking** — Retrofit2 + OkHttp3
- **Image Loading** — Glide
- **Loading Effect** — Facebook Shimmer
- **API** — [Jikan v4](https://jikan.moe/) (free, no API key needed)

---

## 🚀 How to Run

### Requirements
- Android Studio Hedgehog (2023.1.1) or newer
- Android device or emulator — API 24+ (Android 7.0+)
- Internet connection (for live anime data)

### Steps

```bash
# 1. Clone this repository
git clone https://github.com/YOUR_USERNAME/AnimeZone.git

# 2. Open in Android Studio
#    File → Open → select the AnimeZone folder

# 3. Wait for Gradle to sync (first time takes ~2 minutes)

# 4. Click Run ▶ or press Shift+F10
```

No API key needed — Jikan API is completely free and open.

---

## 📁 Project Structure

```
app/src/main/
├── java/com/animezone/
│   ├── model/              # Anime, Story, API response data classes
│   ├── network/            # Retrofit service + ApiClient singleton
│   ├── repository/         # AnimeRepository (all data logic here)
│   ├── adapter/            # AnimeAdapter, StoryAdapter (with DiffUtil)
│   └── ui/
│       ├── home/           # HomeActivity + HomeViewModel
│       ├── story/          # StoryActivity (full-screen story viewer)
│       └── detail/         # DetailActivity
└── res/
    ├── layout/             # All XML screen and item layouts
    ├── drawable/           # Gradients, shapes, icon backgrounds
    └── values/             # Colors, themes, strings
```

---

## 🤝 Contributing

Pull requests are welcome! For major changes, please open an issue first to discuss.

1. Fork the repo
2. Create your branch: `git checkout -b feature/my-feature`
3. Commit: `git commit -m 'feat: add my feature'`
4. Push: `git push origin feature/my-feature`
5. Open a Pull Request

---

## 📄 License

MIT License — free to use, modify and distribute.

---

<div align="center">
Made with ❤️ and Kotlin
</div>
