# Technical References

These official sources define the platform constraints and package-size assumptions used in the M0 design. Recheck them when implementing the related milestone because upstream documentation and releases change.

## Kali Linux
- NetHunter overview and edition capabilities: https://www.kali.org/docs/nethunter/
- NetHunter Rootless installation and limitations: https://www.kali.org/docs/nethunter/nethunter-rootless/
- Kali installation-size estimates: https://www.kali.org/docs/installation/installation-sizes/
- Kali metapackages and selectable tool groups: https://www.kali.org/docs/general-use/metapackages/

## Android
- Background execution limits: https://developer.android.com/about/versions/oreo/background
- Foreground service start restrictions: https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start
- Android Gradle Plugin versions and Gradle compatibility: https://developer.android.com/build/releases/about-agp
- Jetpack Compose BOM: https://developer.android.com/develop/ui/compose/bom
- Compose releases: https://developer.android.com/jetpack/androidx/releases/compose
- Activity releases: https://developer.android.com/jetpack/androidx/releases/activity

## Kotlin
- Kotlin release history: https://kotlinlang.org/docs/releases.html

## Design implications
1. Rootless Kali is a userspace environment, not a replacement kernel.
2. Advanced NetHunter hardware features depend on device-specific kernel and driver support.
3. Kali storage varies substantially with selected metapackages and desktop.
4. Android background work must use supported lifecycle/foreground-service patterns.
5. Build plugin, Gradle, Kotlin, and Compose versions must be pinned as a compatible stable set.
