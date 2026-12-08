# Dependency updates

The November 29, 2026 audit checked the version catalog, hardcoded Gradle dependencies, native build tools and GitHub Actions against upstream release metadata. Stable dependencies keep their stable release channel. Dependencies already on alpha, beta, release-candidate or development releases advance within those channels when all required artifacts remain compatible.

## Retained versions

- Kotlin and the Compose compiler stay on **2.4.21**, the [latest stable Kotlin release](https://kotlinlang.org/docs/releases.html). Kotlin 2.5 previews change common-source incremental compilation and can fail ABI edits with `EXPECT_ACTUAL_IR_MISMATCH`. See [build performance](build-performance.md#local-edit-regression-in-kotlin-25).
- The vendored libopus revision stays on **a8b2545eec71e0f53ecead2d583e7b6baa42684d**. It already includes commits after the latest stable [v1.6.1](https://github.com/xiph/opus/releases/tag/v1.6.1). A move to another development revision needs decoder validation rather than an automatic version bump.

The former Media3 hold for Android 17 media controls is obsolete. [Issue #4404](https://github.com/MetrolistGroup/Metrolist/issues/4404) is closed, and the catalog now uses 1.12.0-rc01. Check notification controls and playback on Android after Media3 changes.

## Upstream limitations

Android uses the Compose alpha BOM to align its framework modules. Navigation3 1.3.0-alpha05 brings Compose 1.14 alpha components; mixing those with the older Foundation module caused `NoSuchFieldError: isTrackpadPanHoverFixEnabled` during touch input. Keep the BOM on the shared Android API dependency so application callers receive the same constraints.

Navigation3 1.3.0-alpha05 still performs the unchecked z-index lookup behind `NavDisplayZIndexFallback`. Keep that transform until an upstream release fixes it. See [navigation](development.md#navigation).

The current ktlint engine embeds a Kotlin compiler that uses `sun.misc.Unsafe`. Java 25 reports that deprecated access during lint. JVM tests already permit their dependencies' Unsafe access explicitly; the build tool warning remains visible.

## Cast TLS

The current Cast sender accepts self-signed TLS certificates on the selected LAN connection without authenticating the receiver. Android lint reports two `TrustAllX509TrustManager` warnings for this shared code. These warnings remain visible. Receiver authentication needs a separate Cast protocol change and receiver testing.
