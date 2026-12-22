# Build performance

## CI path selection

[CI](../.github/workflows/ci.yml) uses one Linux selection job and runs cheap repository checks there. Docs-only changes need no build runner. Common production sources and Compose resources select Android. Common tests and JVM shared sources also select Android. Global build inputs and unreadable diffs select every check. Deleted paths and both sides of renames count. See [CI path selection](checks.md#ci-path-selection) for job counts and manual packaging commands.

Main pushes run Android ktlint and unit tests. CI skips debug APK assembly on push because the release workflow builds the published APK from the tag. Tests still compile their dependencies.

## Release packaging

A version-only bump and its release metadata do not rerun verification; PR CI on the same source revision is the only check. The tag job builds `:androidApp:assembleRelease` and skips `lintVitalRelease` because debug verification already runs lint. Release packaging keeps the APK signature checks, the tag-to-`appVersion` version check and changelog-based publication. See [releasing](releasing.md) for the release flow and retries.

## Caches

Pull requests restore caches without saving them.

Room's schema argument is an `InputDirectory` with relative path sensitivity, following the [Room schema export example](https://developer.android.com/training/data-storage/room/migrating-db-versions#export-schemas), so KSP does not treat the checkout's absolute path as an input. Compare every file under `shared/schemas` after generation. Android string catalogs and shared Compose accessors are cacheable Gradle tasks.

Gradle setup restores dependencies and the local task cache. Configuration-cache keys include the runner, cache scope, a configuration fingerprint and the commit SHA; restores fall back only within the same fingerprint. Credential-bearing jobs never persist the configuration cache, and release packaging runs with `--no-configuration-cache`.

Verification builds use an empty source revision to avoid rebuilding on every commit; published binaries carry the real revision. Do not substitute timestamps or credentials to get cache hits.

Every job runs on standard GitHub-hosted runners, which are free and unlimited for public repositories. Keep the pinned upstream cache actions; the standard runner cache backend needs no extra configuration.

## Runners

Standard Linux runners provide 4 vCPU and 16 GB. They are slower than the dedicated tiers this project previously rented, so Android job timeouts allow for roughly twice the old duration.

## Local edit regression in Kotlin 2.5

The build uses Kotlin and the Compose compiler 2.5.0. Kotlin 2.5 [disables](https://github.com/JetBrains/kotlin/blob/v2.5.0/libraries/tools/kotlin-gradle-plugin/src/common/kotlin/org/jetbrains/kotlin/gradle/plugin/PropertiesProvider.kt) `kotlin.jvm.enableIncrementalCompilationOfCommonSources` by default, so any `commonMain` edit reports `Incremental compilation might be incorrect (KT-62686)` and rebuilds all shared sources. Enabling that option failed common ABI edits with `EXPECT_ACTUAL_IR_MISMATCH` during preview testing. Keep the safe default until incremental ABI changes have been verified with a fixed compiler.

Kotlin 2.5's unused-result diagnostics use unnamed locals (`val _ = ...`) where validation, cleanup or a callback intentionally discards a result.

`gradle.properties` does not set the internal property because KGP reports its use. Do not disable `kotlin.internal.jvm.enableKmpClasspathMetadataForIncrementalCompilation`; [Kotlin PR 7638](https://github.com/JetBrains/kotlin/pull/7638) explains why common fragments need that metadata. Fresh CI checkouts compile non-incrementally. Clean `:shared` if a local build misbehaves after changing an expect/actual pair.

Room 3 requires KSP with Kotlin code generation ([Room 3 release notes](https://developer.android.com/jetpack/androidx/releases/room3#3.0.3)). [KSP2](https://github.com/google/ksp/blob/2.3.15/docs/ksp2.md) runs separately from the Kotlin compiler. Room KSP runs only in shared production source sets; `androidApp` does not apply KSP.


## JVM compilation and daemon tuning

- `gradle.properties` and the CI Gradle workflows reserve 512 MB of JIT code cache (`-XX:ReservedCodeCacheSize=512m`) so in-process Kotlin, KSP, R8 and lint do not fill HotSpot's 240 MB default code cache and trigger repeated code-cache full GCs.
- `gradle.properties` enables `org.gradle.configuration-cache.parallel=true` to parallelize configuration-cache serialization and loading.
- `shared` and `androidApp` disable Compose trace markers (`includeTraceMarkers = false`) while keeping source information enabled for stack trace mapping.
- `generateResourceAccessorsForCommonMain` packs `(catalogIndex, offset, size)` resource triples into ASCII VLQ string literals and delegates through shared `lazyString` and `lazyPlurals` helpers instead of emitting one `by lazy { ... }` lambda and integer vararg list per resource.
- `shared` and `androidApp` detect non-empty locale string catalogs with a streaming StAX reader instead of DOM-parsing every `strings.xml` during configuration.
- Do not enable Kotlin's `-Xbackend-threads` greater than 1 on Kotlin 2.5.0: `org.jetbrains.kotlin.codegen.inline.InlineCache` stores class bytes in an unsynchronized `SLRUMap` and throws `ArrayIndexOutOfBoundsException` during concurrent inline code generation.
