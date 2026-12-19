# Modern IP Camera (Android)

This is a new Android Studio / Gradle application alongside the original Eclipse/Ant project in `droidipcam/`. The legacy project is preserved unchanged so the modernization can be reviewed and migrated incrementally.

## Current implementation

- Kotlin Android application using AndroidX.
- CameraX preview using the back camera.
- Runtime camera permission request.
- Camera binding is scoped to the Activity lifecycle; the CameraX provider is unbound before rebinding.
- JVM unit-test baseline and GitHub Actions build workflow.
- Java 17 toolchain, Android Gradle Plugin 8.9.1, Gradle 8.11.1, compile/target SDK 35, minimum SDK 26.

## Open in Android Studio

1. Open the `modern-android/` directory as a project.
2. Allow Gradle sync to complete.
3. Connect an Android device with a camera (or use an emulator with a configured virtual camera).
4. Run the `app` configuration and grant camera permission.

The CI workflow builds the debug APK and runs JVM unit tests. A physical-device smoke test is still required to validate camera behavior across OEMs.

## Streaming roadmap

The current milestone is a buildable CameraX foundation, not a finished network camera. The agreed product direction is local Wi-Fi and Internet viewing, video plus audio, 1–5 viewers, background operation, and WebRTC.

The next milestone must add and validate:
- WebRTC peer connection and CameraX-to-WebRTC video source integration.
- Microphone capture and runtime audio permission.
- An authenticated signaling service (WebSocket/HTTPS), room lifecycle, and ICE server configuration.
- A user-visible foreground service with persistent notification for supported background capture.
- TURN infrastructure for networks where direct ICE connectivity fails.
- Viewer client and end-to-end tests on real devices and different networks.

No signaling URL, TURN credentials, or backend deployment target were supplied. The app therefore does not pretend to provide working remote streaming yet. Do not expose a camera stream publicly without authentication, transport encryption, and explicit user controls.

## Why the legacy app remains

The original app uses Camera1, old native NDK/Ant tooling, and a Flash/FLV-oriented browser player. Replacing those pieces safely requires a staged media migration and device/network testing. Keeping the old source intact makes the first modernization milestone reversible.
