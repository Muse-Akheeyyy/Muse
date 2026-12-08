# Dependency updates

The December 8, 2026 audit checked the version catalog, hardcoded Gradle dependencies, native build tools and GitHub Actions against upstream release metadata. Stable dependencies keep their stable release channel. Dependencies already on alpha, beta, release-candidate or development releases advance within those channels when all required artifacts remain compatible.

Kotlin and the Compose compiler use **2.5.0**, KSP **2.3.15** and Compose Multiplatform **1.13.0**. Kotlin 2.5 disables incremental common-source compilation by default; keep that safe default and mark an intentionally discarded result with `val _ =`. See [build performance](build-performance.md#local-edit-regression-in-kotlin-25).

## Retained versions

- The vendored libopus revision stays on **a8b2545eec71e0f53ecead2d583e7b6baa42684d**. It already includes commits after the latest stable [v1.6.1](https://github.com/xiph/opus/releases/tag/v1.6.1). A move to another development revision needs decoder validation rather than an automatic version bump.

The former Media3 hold for Android 17 media controls is obsolete. [Issue #4404](https://github.com/MetrolistGroup/Metrolist/issues/4404) is closed, and the catalog now uses 1.12.0-rc01. Check notification controls and playback on Android after Media3 changes.

## Upstream limitations

Android declares Animation, Foundation, Material ripple, Material 3, Runtime and UI individually in the catalog and exports them from the shared Android source set. Each family keeps its own version: the framework modules use 1.14.0-alpha02 and Material 3 uses 1.6.0-alpha02. Their Gradle metadata aligns related artifacts within each family, such as UI text and graphics or runtime saveable, without a BOM.

Keep Foundation compatible with the UI version Navigation3 selects. Mixing the newer UI module with an older Foundation caused `NoSuchFieldError: isTrackpadPanHoverFixEnabled` during touch input. Check Android's resolved runtime dependencies and exercise scrolling after changing these versions.

Navigation3 1.3.0-alpha06 still performs the unchecked z-index lookup behind `NavDisplayZIndexFallback`. Keep that transform until an upstream release fixes it. See [navigation](development.md#navigation).

Car App Library 1.9 still requires `MediaSessionCompat.Token` in `MediaPlaybackManager.registerMediaPlaybackToken`. AndroidX Media 1.8 deprecates that type without providing a replacement accepted by this Car App API. The service retains the compatibility token with scoped deprecation annotations so templated Android Auto controls keep working.

The current ktlint engine embeds a Kotlin compiler that uses `sun.misc.Unsafe`. Java 25 reports that deprecated access during lint. JVM tests already permit their dependencies' Unsafe access explicitly; the build tool warning remains visible.

## Cast TLS

The current Cast sender accepts self-signed TLS certificates on the selected LAN connection without authenticating the receiver. Android lint reports two `TrustAllX509TrustManager` warnings for this shared code. These warnings remain visible. Receiver authentication needs a separate Cast protocol change and receiver testing.
