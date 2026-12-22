# Romanization and language detection

Muse uses [glyphmind 0.3.0](https://github.com/nyxiereal/glyphmind) for common Kotlin romanization and local language detection. Android consumes its JVM variant through Gradle module metadata. There is no JavaScript engine or platform transliteration API in this path.

## Display and timing

`lyricsRomanizationEnabled` remains the generation and display gate. The Larger text setting, original-script toggle, enabled language list and `cyrillicByLine` retain their behavior. Provider romanization remains authoritative.

For word-synced lyrics, Metrolist sends lead and backing vocals to Glyphmind separately so syllables stay with their singer. It puts the romanized words back in their original order and preserves timestamps, background flags and spacing flags.

Japanese uses the NORMAL-mode Kuromoji 0.9.0 lattice algorithm ported to Kotlin. Kana rules and sokuon splitting retain Muse's output. Mandarin uses the former JVM MPY1 table. Arabic, Thai, Hangul, Devanagari, Gurmukhi and Cyrillic retain the bundled rules.

Han-only lines use the local detector when confident. Short or uncertain lines retain the lyric's Japanese/Chinese context heuristic. This can change routing for mixed Japanese/Chinese lyrics.

## Downloads and storage

Only an enabled language used by the lyrics triggers a pack download. Japanese preparation includes kana-only lines to preserve the existing JVM tokenizer output. Chinese now needs a first-use download on Android. Without a verified pack, kanji and Mandarin stay unchanged; kana can still use the bundled converter. Plain lyrics remain available during preparation and failures retry on a later request.

The host shares one lazy `DictionaryPacks` store between the romanizer and detector. Glyphmind asks for each pack in byte ranges of at most 1 MiB, and the host fetches each range with an HTTP `Range` request, a byte limit and a 60-second timeout. It accepts `206 Partial Content` with the matching `Content-Range`, or `200 OK` only when the range covers the whole pack. Glyphmind keeps completed ranges in `.<id>.part`, so a slow or interrupted download of the 14.5 MB Japanese pack resumes on the next request instead of restarting. Glyphmind pins release URLs under `nyxiereal/glyphmind`, byte sizes and SHA-256. Core uses tag `dict-v2`; the compatible Japanese and Mandarin packs retain `dict-v1`. It verifies the complete file, serializes installs, and renames a complete staging directory atomically.

Packs install in `noBackupFilesDir/glyphmind`.

After successful preparation, Muse removes the retired `japanese-dictionary` directory. Packs stay outside evictable caches. Glyphmind's [pack documentation](https://github.com/nyxiereal/glyphmind/blob/main/docs/packs.md) describes generation, formats and notices.

## Local detection and translation

Glyphmind checks scripts and a lazily loaded character n-gram model trained on attributed Tatoeba and FLORES-200 data. It returns an unknown result when uncertain or when no letters are present. The model covers the translation catalog's language families; regional tags share their base language. Hindi written in Latin script is not a separately trained class.

Automatic translation checks each main/background vocal locally. It tests the whole line, script runs and overlapping three-word passages for a confident foreign language. No paid detection request or separate detector model setting remains. Translation still uses the selected provider, and forced requests still bypass detection. Unknown text does not trigger automatic translation.

This is statistical classification, so short interjections, names and short phrases in a shared script can be missed or misclassified. It does not reproduce an AI model's semantic judgment. The library README reports held-out accuracy and unknown rates; those sentence scores are not a lyric benchmark. Manual translation remains available for uncertain lyrics.

Completed cached translations survive detector-policy changes when source, target, translation mode and provider configuration match. Negative decisions carry the new local-detection policy and cannot suppress forced translation.

## Verification

```bash
./gradlew --max-workers=2 :shared:testAndroidHostTest
./gradlew --max-workers=2 :androidApp:assembleStandardDebug
./gradlew --max-workers=2 :androidApp:dependencyInsight --configuration standardDebugRuntimeClasspath --dependency glyphmind
```

Glyphmind's repository owns the tokenizer oracle, romanizer regression tests, pack installation failure tests and held-out model check.

Muse's `GlyphmindDictionaryWiringTest` runs on Android host tests with temporary storage and Ktor MockEngine. It covers core and Mandarin installs through range responses, resuming an interrupted multi-range download, offline reuse and detection, core-only Korean conversion, HTTP status and size checks, corrupted data, storage failures, cancellation and cleanup of the legacy directory.

The bundled upstream `NOTICE.md` and `LICENSE` stay at `files/licenses/glyphmind/`; the retained third-party texts sit in its `licenses/` subdirectory, matching the notice. Shared JAR verification checks those references and packaged files; release verification checks the retained files in the final package.

The dependency is `com.github.nyxiereal.glyphmind:glyphmind:0.3.0` on JitPack. The JitPack repository in `settings.gradle.kts` is scoped to that group.
