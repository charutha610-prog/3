# VCam - GitHub APK Build

## Build APK with GitHub Actions
1. Create a new GitHub repository.
2. Upload all files and folders from this project (including the hidden `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build VCam APK** and click **Run workflow**, or push to the `main` branch.
5. Open the completed workflow run.
6. Under **Artifacts**, download `VCam-debug-apk`.
7. Extract the downloaded ZIP. The APK is `app-debug.apk`.

## What this starter APK does
- Opens Android's photo picker and previews the selected image.
- Opens Android's video picker and plays the selected video in a looping preview.
- Runs on Android 8.0+ (minSdk 26), including Android 11.

## Important limitation
This starter app previews selected media inside VCam only. It does **not** create a system-wide virtual camera and does not replace the camera feed in WhatsApp, Chrome, or other apps. Android does not expose a normal public API for an ordinary app to replace another app's camera stream. Device/root/framework-specific work and compatibility testing would be required for that separate feature.

## Build details
- Android Gradle Plugin 8.7.3
- JDK 17
- Compile SDK 35
- Debug APK (not Play Store release-signed)
