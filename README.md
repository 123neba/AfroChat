<!--
╔═══════════════════════════════════════════════════════════════╗
║                                                               ║
║   █████╗ ███████╗██████╗  ██████╗  ██████╗██╗  ██╗ █████╗ ████████╗
║  ██╔══██╗██╔════╝██╔══██╗██╔═══██╗██╔════╝██║  ██║██╔══██╗╚══██╔══╝
║  ███████║█████╗  ██████╔╝██║   ██║██║     ███████║███████║   ██║   
║  ██╔══██║██╔══╝  ██╔══██╗██║   ██║██║     ██╔══██║██╔══██║   ██║   
║  ██║  ██║██║     ██║  ██║╚██████╔╝╚██████╗██║  ██║██║  ██║   ██║   
║  ╚═╝  ╚═╝╚═╝     ╚═╝  ╚═╝ ╚═════╝  ╚═════╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝   
║                                                               ║
║      Smart • Lightweight • Offline-First Chat for Africa      ║
╚═══════════════════════════════════════════════════════════════╝
-->
<div align="center">

# 🌍 AfroChat

[![GitHub followers](https://img.shields.io/github/followers/123neba?style=flat-square&logo=github)](https://github.com/123neba)
[![Android](https://img.shields.io/badge/Android-API%2021%2B-brightgreen?style=flat-square&logo=android)](https://developer.android.com)
[![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)](LICENSE)
[![Firebase](https://img.shields.io/badge/Firebase-Realtime%20DB-orange?style=flat-square&logo=firebase)](https://firebase.google.com)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen?style=flat-square)](http://makeapullrequest.com)

### ⚡ Lightweight • 📶 Offline‑first • 🔐 No phone number

**The chat app that works when the internet doesn't – built for Africa**

</div>

---

## 🎯 Why AfroChat?

| Problem | Solution |
|---------|----------|
| 💸 Expensive data | Offline queue – send later |
| 📶 Unstable internet | Auto‑sync when online |
| 📱 Low‑end phones | APK < 18 MB, Android 5.0+ |
| 🔄 SIM change | Username login (no phone #) |
| 🔋 Battery drain | Sync every 15 min |

---

## ✨ Features

| ✅ Now | 🚀 Soon |
|--------|---------|
| Username auth | Amharic / Swahili UI |
| One‑to‑one chat | AI spam detection |
| Offline queue | M‑Pesa / Telebirr |
| Image sharing | Study groups |
| Dark mode | Business tools |

---

## 🏗️ Architecture
UI → ViewModel → UseCase → Repository
↙ ↘
Room Firebase RTDB
↖ ↙
WorkManager

text

- **Room** = offline queue (source of truth)
- **Firebase RTDB** (no Firestore, no Auth SDK)
- **WorkManager** = sync every 15 minutes

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Kotlin / Java |
| UI | XML + RecyclerView |
| Local DB | Room (SQLite) |
| Remote DB | Firebase Realtime DB |
| Storage | Firebase Storage |
| Sync | WorkManager |
| Auth | Custom (username/password) |

---

## 📦 Quick Start

```bash
git clone https://github.com/123neba/AfroChat.git
Open in Android Studio

Add your google-services.json (Firebase RTDB + Storage)

Run on device / emulator (API 21+)

📁 Project Structure
text
app/
├── activities/      # Login, Chat, etc.
├── viewmodels/      # Auth, Chat ViewModels
├── repository/      # ChatRepo, AuthRepo
├── database/        # Room entities + DAOs
├── firebase/        # Firebase helpers
├── sync/            # WorkManager worker
└── utils/           # NetworkMonitor, Result
🤝 Contribute
🐛 Report bugs

🌍 Translate UI (Amharic/Swahili)

📱 Test on low‑end devices

PRs welcome!

📄 License
MIT © 123neba

<div align="center"> <b>Made with ❤️ for Africa</b><br> 📧 <a href="mailto:melesnebyou@gmail.com">melesnebyou@gmail.com</a> </div> ```