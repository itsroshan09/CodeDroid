# CodeDroid

A Java Android study app for browsing programming examples. Source examples ship as app assets, while account data uses Firebase and a local SQLite helper.

**Java · Android SDK 34 · Gradle 8.4 · Firebase Realtime Database**

## Why I built this

While studying Android, I wanted a searchable collection of short programs that I could read on a phone. I used the project to connect Android concepts such as activities, intents and asset loading with a second problem, collecting feedback about the material.

## How it works

| Source | Responsibility |
| --- | --- |
| [app/src/main/assets/Activity LifeCycle](app/src/main/assets/Activity%20LifeCycle) | An example of the text content bundled with the app. |
| [showcode.java](app/src/main/java/com/dailylife/madcodesall/showcode.java) | Reads an asset filename from an intent and displays its contents. |
| [loginactivity.java](app/src/main/java/com/dailylife/madcodesall/loginactivity.java) | Uses the `users` and `login` database paths and opens local storage. |
| [payment.java](app/src/main/java/com/dailylife/madcodesall/payment.java) | Contains the payment screen. Use test configuration only. |

## Design decisions and trade-offs

The application packages examples as files under `app/src/main/assets`. The main screen filters the list and launches `showcode` with a filename. The reader uses `AssetManager` and renders the file as text. This keeps reading independent of a content server once the user reaches the screen. Updating bundled examples requires rebuilding the app.

Account and feedback features take a different route. The login screen uses local SQLite alongside Firebase. The contact form writes a small feedback object that a separate admin client can read.

## Following an example through the app

1. [MainActivity.java](app/src/main/java/com/dailylife/madcodesall/MainActivity.java) handles selection and search.
2. `showcode` receives `name` and `prgname`. The asset lookup depends on the exact filename.
3. [contact_form.java](app/src/main/java/com/dailylife/madcodesall/contact_form.java) accepts a name, mobile number and message. Use fictional values when checking the write.

## Local setup

### 1. Get the source

```sh
git clone https://github.com/itsroshan09/CodeDroid.git
cd CodeDroid
```

### 2. Configure Android Studio

Open the cloned folder containing `settings.gradle.kts`. Install Android SDK Platform 34 in SDK Manager, select JDK 17 as the Gradle JDK and use the included Gradle 8.4 wrapper. Use a device or emulator running Android 7.0 (API 24) or later.

### 3. Connect a development database

Register `com.dailylife.madcodesall` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits. Create the database before downloading the configuration so it points at the intended instance. If access is denied, check which identity the client presents and test against a restricted development instance. Keep production rules closed.

To test the feedback path, connect the companion admin client to the same development project using its own Android registration. Keep optional payment integrations disabled during the reading demo.

### 4. Build and launch

Sync the project and select the `app` run configuration. To check compilation independently from a connected device, run the following from the root.

```powershell
.\gradlew.bat :app:assembleDebug
```

On macOS or Linux use `sh gradlew :app:assembleDebug`. Look in `app/build/outputs/apk/debug/` for the debug artifact. Launch the app from Android Studio to exercise the screens.

## Walkthrough

Open a program example and compare the displayed text with the corresponding file in `app/src/main/assets`. If an example is blank, compare the intent filename with the exact asset name, including spaces and case.

## What to verify

These are manual checks for a local build.

| Scenario | What to inspect |
| --- | --- |
| Open Activity LifeCycle | Compare the displayed example to the text asset with the same name. |
| Search, select, then clear | Verify that a filtered row still opens the intended asset. |
| Submit a test feedback message | Look for a new child under `feedback` containing the three submitted values. |

## What I would improve next

Replace parallel display names and filenames with one structured catalog entry per example. I would also separate local reading from sign-in so a network outage cannot prevent access to the packaged material.
