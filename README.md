# PotatoTube Kids

**TV-first native Android Jellyfin client — early UI scaffold**

PotatoTube Kids is intended for Android TV / Fire TV first, with an Android phone companion experience planned for parent controls.

## Current scaffold (v0.2.0)
- Kotlin + Jetpack Compose Android project.
- TV-first browsing layout with a left navigation rail.
- Standard YouTube-inspired visual language: light browsing, red accents, dark player surface.
- Featured banner and shelves for Continue Watching, Recently Added and Favourite Shows.
- D-pad-focusable navigation and cards.
- Launcher entry points for Android TV / Fire TV and phones.

## Not implemented yet
This is a UI scaffold, **not a working or production-ready child-safety app**:
- No Jellyfin sign-in, API integration, metadata or library filtering.
- No functional video playback (Media3 dependencies are present but not wired).
- No real search or favourites persistence.
- No parent dashboard or PIN.
- No screen-time enforcement, bedtime rules, cross-device timer or session arbitration.
- No backend or production security.

Demo cards use local placeholder data. Do not deploy this as a child-restriction solution.

## Build requirements
- Android Studio with Android SDK 36.
- JDK compatible with the installed Android Gradle Plugin.
- Open this folder as an Android Studio project and sync Gradle.

The initial ZIP did not include Gradle wrapper scripts/JAR. Add a wrapper from Android Studio or with an installed Gradle distribution before using command-line or CI builds.

## Planned implementation order
1. Stabilise and compile the TV UI on an Android TV emulator.
2. Connect a dedicated, restricted Jellyfin Kids user/library (never embed an administrator API key in the APK).
3. Implement Media3 playback and approved-library-only search.
4. Build the phone-only, PIN-protected parent dashboard.
5. Add a server-authoritative policy service for daily limits, bedtime, extra time and one-active-device enforcement.
6. Test on Fire TV and Android phones before any family use.

## Security principle
Jellyfin administrator credentials must never be embedded in the app or exposed in stream URLs. Child access should be restricted at the server and enforced by a trusted policy backend.

## Licence
No licence has been selected yet. All rights reserved by default; do not assume this repository grants reuse rights.
