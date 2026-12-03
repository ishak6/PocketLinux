# Build and Test Guide

## Requirements
- JDK 17
- Android SDK Platform 36
- Android Build Tools 36.0.0
- Gradle 9.6.0
- Android ARM64 phone or emulator for device testing

## Build
From the repository root, run:

    gradle --no-daemon :app:assembleDebug

Expected APK:

    app/build/outputs/apk/debug/app-debug.apk

## Unit tests

    gradle --no-daemon :app:testDebugUnitTest

## Install on a connected Android device

    adb install -r app/build/outputs/apk/debug/app-debug.apk

## Current M1 scope
The current build is the native Android UI foundation. The terminal screen is deliberately a non-executing preview until the Kali runtime and terminal backend are implemented. No Kali rootfs is bundled in the APK at this stage.

## CI
GitHub Actions runs the debug build and JVM unit-test task on pushes to main and pull requests. APK artifacts are uploaded only after a successful build and test run.
