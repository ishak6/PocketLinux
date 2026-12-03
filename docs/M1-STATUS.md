# M1 Implementation Status

## Implemented in the current baseline
- Android Gradle application module.
- Kotlin + Jetpack Compose + Material 3.
- MainActivity and navigation drawer with 14 feature destinations.
- Dashboard with No-Root default and Root-mode safety notice.
- Terminal preview that explicitly does not execute commands before the runtime exists.
- Light/dark theme toggle.
- GitHub Actions build/test pipeline and APK artifact upload configuration.

## Not yet implemented
- Kali rootfs download/provisioning and runtime.
- Real shell/PTY execution.
- Root backend and device capability detection.
- Real package, file, Git, SSH, server, monitoring, desktop, and AI integrations.
- Persistent settings, dependency injection, local database, automated UI tests.
- Physical-device installation and screenshots.

## Build validation history
- First CI attempts exposed an obsolete Android SDK tools package request and then a license-pipeline exit-code issue.
- Both workflow issues were corrected in the main branch.
- A new CI run is required against the corrected workflow before the APK build can be considered validated.
