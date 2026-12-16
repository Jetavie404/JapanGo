# JapanGo 🇯🇵

JapanGo is an offline-first Android Japanese-learning app.

## Current foundation
- Native Android app built with Kotlin and Jetpack Compose.
- Dark Liquid Glass-inspired interface.
- Home dashboard with locally persisted daily streak and XP.
- Learning, Practice, JLPT and Profile sections as the initial app shell.
- Custom wallpaper picker using an image selected from the device gallery.
- No account, backend, remote database or runtime API.

## Build APK
GitHub Actions builds a debug APK on every push to `main` and when manually triggered.

1. Open the repository's **Actions** tab.
2. Select **Android APK**.
3. Open the latest successful run.
4. Download the `JapanGo-debug-apk` artifact.

The workflow uses JDK 17 and Gradle 8.9.

## App identity
- App name: JapanGo
- Application ID: `com.japango.app`
- Launcher icon: temporary Android default icon; can be replaced later in the Android resources.

## Roadmap
- Complete Hiragana and Katakana lessons.
- Kanji, vocabulary and grammar content for JLPT N5–N1.
- Offline audio, reading and listening exercises.
- Flashcards with spaced repetition, quizzes and mistake review.
- Room database for structured lessons and learning progress.
- Streak calendar, daily goals and achievements.
- Customizable Liquid Glass appearance.

All learning content will be bundled with the app so core lessons work offline. The current commit is the project foundation, not the completed curriculum.
