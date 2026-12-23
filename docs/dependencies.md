# Dependency updates

Stable dependencies stay on their stable release channel. Dependencies already on preview releases can move to newer previews when their callers stay compatible. Versions live in `gradle/libs.versions.toml`; this page records only holds, workarounds and upstream limitations.

Kotlin and the Compose compiler use **2.5.0**, KSP **2.3.16** and Compose Multiplatform **1.13.0**. Kotlin 2.5 disables incremental common-source compilation by default; keep that safe default and mark an intentionally discarded result with `val _ =`. See [build performance](build-performance.md#local-edit-regression-in-kotlin-25).

## Android Compose versions

Android declares Animation, Foundation, Material ripple, Material 3, Runtime and UI individually in the catalog and exports them from the shared Android source set. Each family has its own version. The framework modules use 1.14.0-alpha03 and Material 3 uses 1.6.0-alpha03. Their Gradle metadata aligns related artifacts within each family, such as UI text and graphics or runtime saveable, without a BOM.

Keep Foundation compatible with the UI version selected by Navigation3. Mixing the newer UI module with older Foundation caused `NoSuchFieldError: isTrackpadPanHoverFixEnabled` during touch input. Check Android's resolved runtime dependencies and exercise scrolling after changing these versions.

## Retained versions

- The vendored libopus revision stays on **a8b2545eec71e0f53ecead2d583e7b6baa42684d**. It already includes commits after the latest stable [v1.6.1](https://github.com/xiph/opus/releases/tag/v1.6.1). A move to another development revision needs decoder validation rather than an automatic version bump.

## Upstream limitations

Navigation3 1.3.0-alpha07 still performs the unchecked z-index lookup behind `NavDisplayZIndexFallback`. Keep that transform until an upstream release fixes it. `androidApp/build.gradle.kts` rewrites `NavDisplay` so a scene without a recorded z-index animates as z-index 0; without it, navigation crashes with `There is no key AnimatedSceneKey`.

Kotlin 2.5's unused-result diagnostics use explicit unnamed locals where validation, cleanup or callbacks intentionally discard a result. Android SDK setup and Opus toolchain installation use the [Android CLI](https://developer.android.com/tools/agents/android-cli/commands/sdk.md.txt) instead of deprecated `sdkmanager` calls.

Gradle's problem summary threshold is raised from 15 to 1,000 per problem type so compiler warnings remain visible during upgrades.
Car App Library 1.9 still requires `MediaSessionCompat.Token` in `MediaPlaybackManager.registerMediaPlaybackToken`. AndroidX Media 1.8 deprecates that type without providing a replacement accepted by this Car App API. The service retains the compatibility token with scoped deprecation annotations so templated Android Auto controls keep working.

The current ktlint engine embeds a Kotlin compiler that uses `sun.misc.Unsafe`. Java 25 reports that deprecated access during lint. JVM tests already permit their dependencies' Unsafe access explicitly; the build tool warning remains visible.

## Cast TLS

The current Cast sender accepts self-signed TLS certificates on the selected LAN connection without authenticating the receiver. Android lint reports two `TrustAllX509TrustManager` warnings for this shared code. These warnings remain visible. Receiver authentication needs a separate Cast protocol change and receiver testing.

## Discord Rich Presence

Muse implements OAuth2 with PKCE and Gateway v10 in shared Kotlin. The [Social SDK 1.11.25943 release notes](https://discord.com/developers/docs/social-sdk/release_notes.html) and [activity definitions](https://discord.com/developers/docs/social-sdk/classdiscordpp_1_1Activity.html) describe the reference client. Muse ships no native Discord library. Check the [Gateway activity fields](https://docs.discord.com/developers/events/gateway-events#activity-object) when updating the Kotlin payload.

Discord documents `openid` and `sdk.social_layer_presence` as [Social SDK scopes](https://docs.discord.com/developers/discord-social-sdk/core-concepts/oauth2-scopes). Its public documentation does not confirm that a custom client can use the resulting bearer token directly on the Gateway or the `external-assets` endpoint. Account enforcement risk remains unresolved.

Muse links song details to YouTube Music and uses the stream URL field only for streaming. Buttons accept HTTP and HTTPS links without credentials. Artwork registration accepts HTTPS links on the same image hosts as Listen Together.
