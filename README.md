# Nokia 1600 Simulator — Android 10 (v1.2)

Native Android Java project inspired by the Nokia 1600 keypad-phone interface.

## Included
- Portrait phone shell, classic monochrome LCD and keypad
- Live time on home and clock screens
- Soft-key navigation and menu selection
- Demo screens: Messages, Contacts, Call register, Settings, Clock, Calculator, Games and Extras
- Demo settings and calculator input screen

## Build an APK
1. Install Android Studio on a computer.
2. Install Android SDK Platform 35 and Java 17 (Android Studio can manage these).
3. Open this project folder (`Nokia1600Simulator`) in Android Studio.
4. Wait for Gradle sync to finish.
5. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. Android Studio creates the APK under `app/build/outputs/apk/debug/app-debug.apk`.
7. Copy that APK to the Android 10 phone and install it. If Android asks, allow installation from the file manager you used.

## App configuration
- Application ID: `id.simulator.nokia1600`
- minSdk: 23
- targetSdk: 29 (Android 10)
- Java source; no third-party runtime dependencies

## Important
This app is an interface simulator, not an emulator of Nokia RH-64/DCT4 firmware. It does not run the uploaded `.420` / `.42ia` firmware, use a SIM, connect to a mobile network, or send real SMS. Firmware assets require separate identification and compatible conversion before they can be integrated.


## Build APK automatically with GitHub Actions
This project includes `.github/workflows/build-apk.yml`.
1. Upload the project contents to a GitHub repository (create a new repository, then upload all files).
2. Open the repository's **Actions** tab.
3. Select **Build Nokia 1600 Simulator APK** and choose **Run workflow** (or push to `main`).
4. When the workflow completes, open its run and download the artifact named `Nokia1600Simulator-debug-apk`.
5. Extract the artifact ZIP; it contains `app-debug.apk`.

The workflow compiles the project in GitHub-hosted build infrastructure. No APK has been built or tested in this chat environment.
