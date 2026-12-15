# How to Set Up the Project

## Requirements

- Android Studio with support for Android Gradle Plugin 8.12.3
- JDK 17 or newer
- Android SDK Platform 36
- A device or emulator running Android 10 (API 29) or newer

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/VSurendhar/Whatsapp-Status-Saver.git
   ```

2. Add `google-services.json` (see [Configure Firebase](#configure-firebase) below).
3. Open the `Whatsapp-Status-Saver` folder in Android Studio and let Gradle sync.
4. Run the `app` configuration, or build from the command line:

   ```bash
   ./gradlew assembleDebug
   ```

## Configure Firebase

The project uses Firebase Analytics via the Google Services Gradle plugin (`com.google.gms.google-services`), which is applied to the `app` module.

1. In the [Firebase Console](https://console.firebase.google.com/), register or select your Android app with package name `com.voiddevelopers.wastatussaver`.
2. Download `google-services.json` and place it in `app/google-services.json` (or `app/src/google-services.json`).

### Why it is required

During the build, the Google Services plugin parses `google-services.json` and generates the Android string resources (`google_app_id`, `gcm_defaultSenderId`, etc.) that Firebase Analytics needs to identify your Firebase project and initialize at runtime.

### What happens if it is missing

All Gradle builds—including `assembleDebug` and `assembleRelease`—will fail at the `:app:processDebugGoogleServices` (or `:app:processReleaseGoogleServices`) task with an error stating that `google-services.json` is missing from the module's root/source directories.

> [!NOTE]
> `google-services.json` is ignored by Git in `.gitignore`. Do not commit it to the repository.

## Configure secrets

Debug builds work without `secrets.properties`. For Mixpanel analytics and release builds, create `secrets.properties` in the project root:

```properties
mixpanel_token=your_mixpanel_project_token
SIGNING_KEY_ALIAS=your_key_alias
SIGNING_KEY_PASS=your_key_password
SIGNING_STORE_PASS=your_keystore_password
```

If `mixpanel_token` is not set, the app does not crash, but Mixpanel analytics fails silently and no Mixpanel events are recorded.

## Build a release

Place the keystore in the project root as `waStatusSaver.jks`, then run:

```bash
./gradlew assembleRelease   # APK
./gradlew bundleRelease     # App Bundle
```

Do not commit `secrets.properties`, `google-services.json`, or the keystore.
