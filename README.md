# CodeDroid

A Java Android study app for browsing programming examples. Source examples ship as app assets, while account data uses Firebase and a local SQLite helper.

## How it works

| Source | Responsibility |
| --- | --- |
| [app/src/main/assets/Activity LifeCycle](app/src/main/assets/Activity%20LifeCycle) | An example of the text content bundled with the app. |
| [showcode.java](app/src/main/java/com/dailylife/madcodesall/showcode.java) | Reads an asset filename from an intent and displays its contents. |
| [loginactivity.java](app/src/main/java/com/dailylife/madcodesall/loginactivity.java) | Uses the `users` and `login` database paths and opens local storage. |
| [payment.java](app/src/main/java/com/dailylife/madcodesall/payment.java) | Contains the payment screen. Use test configuration only. |

## Local setup

Open the repository root in Android Studio with Android SDK 34 installed. Use a device or emulator running API 24 or later.

Register `com.dailylife.madcodesall` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits.

Sync Gradle and run the `app` configuration. To build a debug APK from the root, use `./gradlew :app:assembleDebug` or `.\gradlew.bat :app:assembleDebug` on Windows.

## Walkthrough

Open a program example and compare the displayed text with the corresponding file in `app/src/main/assets`. If an example is blank, compare the intent filename with the exact asset name, including spaces and case.
