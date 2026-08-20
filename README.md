# 🇮🇩 English.Terjemah 🇬🇧

**English.Terjemah** is a modern Android application designed to help Indonesian users learn English through translation, vocabulary, conversations, and practical language learning features.

The application focuses on making English learning simple, interactive, and accessible for everyday use.

> 🚧 **Project Status:** Actively developed

---

## 📱 About The Project

English.Terjemah is an Android application built with **Kotlin** and **Jetpack Compose**.

The main goal of this project is to create an all-in-one English learning companion for Indonesian users.

The application combines:

* 🇮🇩 Indonesian → English translation
* 🇬🇧 English → Indonesian translation
* 📚 English vocabulary learning
* 💬 Conversation practice
* 📝 Practical English examples
* 🔊 Pronunciation support
* 🎯 Interactive learning experiences

This project is also part of my journey to improve my skills in **Android development, Kotlin, Jetpack Compose, and modern Android architecture**.

---

## ✨ Features

### 🌐 Translation

Translate text between:

**Indonesian → English**

and

**English → Indonesian**

The translation interface is designed to be simple and easy to use.

### 📖 Vocabulary

Learn and review English vocabulary with practical examples.

Vocabulary can be organized into different categories such as:

* Daily Activities
* Food & Drinks
* Travel
* Work
* Education
* Family
* Technology
* Shopping
* Common Expressions

### 💬 Conversation

Practice common English conversations based on real-life situations.

Examples include:

* 👋 Greetings
* 🏪 Shopping
* 🍽️ Restaurant
* ✈️ Travel
* 💼 Workplace
* 🏠 Daily Activities
* 📞 Phone Conversations

### 🔊 Pronunciation

Practice English pronunciation and listening through audio-based learning features.

### 🎯 Learning Progress

The application is designed to gradually help users improve their English skills from beginner to advanced levels.

Learning levels may include:

* A1 — Beginner
* A2 — Elementary
* B1 — Intermediate
* B2 — Upper Intermediate
* C1 — Advanced
* C2 — Proficient

---

## 🛠️ Tech Stack

This application is built using modern Android development technologies.

| Technology            | Usage                           |
| --------------------- | ------------------------------- |
| **Kotlin**            | Main programming language       |
| **Jetpack Compose**   | Modern Android UI               |
| **Material 3**        | UI components and design system |
| **Android SDK**       | Android application development |
| **Gradle Kotlin DSL** | Build configuration             |
| **MVVM**              | Application architecture        |
| **Coroutines**        | Asynchronous operations         |
| **StateFlow**         | Reactive UI state               |
| **Git & GitHub**      | Version control                 |

---

## 🏗️ Architecture

The project follows a modern Android architecture approach.

```text
UI Layer
   │
   ▼
ViewModel
   │
   ▼
Repository
   │
   ▼
Data / API
```

The application is designed with separation of concerns to make the codebase easier to maintain, test, and expand.

---

## 📂 Project Structure

```text
English.Terjemah/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── ...
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── mipmap/
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── gradle/
│
├── .env.example
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md
```

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/stornado345-prog/English.Terjemah.git
```

### 2. Open the project

Open the project using **Android Studio**.

Recommended:

```text
Android Studio
Kotlin
Jetpack Compose
```

### 3. Configure environment variables

If the application requires API keys, create a local environment configuration based on:

```text
.env.example
```

Do **not** commit private API keys or secrets to GitHub.

### 4. Sync Gradle

Allow Android Studio to synchronize the Gradle project.

### 5. Run the application

Connect an Android device or start an Android Emulator and run:

```bash
./gradlew assembleDebug
```

For Windows:

```bash
gradlew.bat assembleDebug
```

---

## 🔐 Security

This project uses environment-based configuration for sensitive values.

Private credentials and API keys should **never** be committed to the repository.

Use:

```text
.env.example
```

as a reference for the required configuration.

---

## 🎨 Design Philosophy

English.Terjemah focuses on a clean and modern learning experience.

The UI aims to provide:

* Minimal interface
* Clear typography
* Easy navigation
* Modern Material 3 components
* Responsive layouts
* Smooth interactions
* Beginner-friendly learning flow

The goal is to make English learning feel less like studying and more like using a practical everyday tool.

---

## 🗺️ Roadmap

### Translation

* [x] Indonesian → English
* [x] English → Indonesian
* [ ] Improve translation accuracy
* [ ] Translation history
* [ ] Copy translation
* [ ] Share translation
* [ ] Text-to-Speech

### Vocabulary

* [ ] Vocabulary categories
* [ ] Flashcards
* [ ] Favorite words
* [ ] Daily vocabulary
* [ ] Vocabulary quiz
* [ ] Spaced repetition

### Conversation

* [ ] Daily conversation lessons
* [ ] Conversation examples
* [ ] Role-play mode
* [ ] Listening practice
* [ ] Speaking practice

### Learning

* [ ] Beginner course
* [ ] Intermediate course
* [ ] Advanced course
* [ ] Learning progress
* [ ] Daily learning goals
* [ ] Achievement system

### Future Improvements

* [ ] Offline learning
* [ ] User profile
* [ ] Learning statistics
* [ ] Dark mode improvements
* [ ] Accessibility improvements
* [ ] AI-powered English tutor

---

## 📸 Screenshots

> Screenshots will be added as the application UI reaches a stable release.

```text
Coming Soon
```

---

## 🎯 Project Goals

The long-term goal of English.Terjemah is to become a complete English learning application for Indonesian users.

Instead of focusing only on translation, the application aims to combine:

```text
Translation
     +
Vocabulary
     +
Conversation
     +
Pronunciation
     +
Grammar
     +
Practice
     +
Progress Tracking
```

into a single Android learning experience.

---

## 👨‍💻 Developer

Developed by **stornado345-prog**.

GitHub:

https://github.com/stornado345-prog

Project:

https://github.com/stornado345-prog/English.Terjemah

---

## 📄 License

This project is currently intended as a personal learning and portfolio project.

License information will be added in a future release.

---

## ⭐ Support

If you find this project interesting, consider giving the repository a ⭐ on GitHub.

Your support helps motivate continued development and improvement of the project.

---

### Built with ❤️ using Kotlin & Jetpack Compose
