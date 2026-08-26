# Bolivian Slang 🇧🇴

Native Android app (Kotlin + Jetpack Compose) that teaches foreigners typical Bolivian
words, expressions, and slang: Chala, Yapa, Camote, Trucho, and more.

The app's interface is fully in English. The Bolivian term and its example sentence stay
in Spanish (that's what the learner is trying to acquire) — everything else (meanings,
categories, region, translations, fun facts) is in English.

## Tech stack
Kotlin + Jetpack Compose + Material 3, Room (local database), DataStore (theme
preference), native Android Text-to-Speech for example audio, MVVM architecture.
minSdk 31 (Android 12) · targetSdk 34.

## How to get the APK
This repo includes a GitHub Actions workflow (`.github/workflows/build-apk.yml`) that
automatically builds the debug APK in the cloud on every push to `main`. Check the
"Actions" tab of the repository, open the latest successful run, and download the
`HablaBoliviano-apk` artifact.

See the full project structure and build instructions in earlier project notes, or open
the project in Android Studio and run `Build > Build APK(s)`.
