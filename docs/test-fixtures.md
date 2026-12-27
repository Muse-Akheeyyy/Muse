# Test fixtures

Checked-in media is synthesized with FFmpeg, not downloaded music, footage or artwork. The tones are dedicated to the public domain under CC0-1.0. FFmpeg and its encoders retain their own licenses; their executables are not distributed. Tests assert media properties rather than exact encoded bytes, which can vary by encoder version.

## Cast authentication

`CastProtocolTest` contains a binary DeviceAuth challenge reduced from OpenScreen's `cast_channel.proto`, using nonce bytes `00` through `0f`. A constructed DeviceAuth response combines those public certificate fixtures with a nonce to check that detached signatures cannot authenticate a TLS channel; it is not a recorded successful exchange.

The CRL corpus retains unchanged `DeviceCertTest` records 6, 16, 20, 23 and 19 from upstream `testsuite1.pb`. They cover a valid empty CRL, revoked leaf SPKI, revoked intermediate serial, a range spanning unsigned 64-bit values, and a range with the wrong issuer. The test CA and CRL CA are used only by the fixture checks. Production authentication always supplies the pinned production roots.

All inputs come from [OpenScreen at 1da31f4a548b128d88695a8fe30e2db31eddcaf2](https://chromium.googlesource.com/openscreen/+/1da31f4a548b128d88695a8fe30e2db31eddcaf2/test/data/cast/common/certificate/). To regenerate, decode the named PEM blocks, retain the five serialized records in the stated order, and Base64-encode their unchanged bytes. The reduced CRL suite is 17,102 bytes with SHA-256 `e747f2589276f6c2b544e998c27594151b8759ce0a8469703e5f67f07eeff9c7`. The [bundled notice](../shared/src/commonMain/composeResources/files/licenses/openscreen/NOTICE.md) lists exact source paths, roots and the BSD license.

## Audio decode fixtures

`shared/src/commonTest/resources/ffmpeg/opus-251.webm` is a two-second 440 Hz stereo tone. `generateOpusTestFixture` embeds it in generated common test code as `OpusTestFixture.kt`, so `WebmOpusTest` can demux the real container and remux it to MP4 without network or audio hardware. The source fixture and its CC0 provenance stay here.

Regenerate with FFmpeg n9.0.2, from the repository root:

```sh
cd shared/src/commonTest/resources/ffmpeg
ffmpeg -f lavfi -i 'sine=frequency=440:sample_rate=48000:duration=2' -ac 2 -c:a libopus -b:a 128k opus-251.webm
```

## Prism backup import

The format was researched from [Yigder/Prism at 498965a9a3031ac3864051a334a0025334ba6a29](https://github.com/Yigder/Prism/tree/498965a9a3031ac3864051a334a0025334ba6a29), under GPL-3.0-or-later. Sources included the exported Room v8 schema and `data/Backup.kt`, `data/db/Database.kt`, `data/PrismLibrary.kt`, `data/OfflineLibrary.kt`, `data/ArtistPrefs.kt` and `data/model/Models.kt` under `app/src/main/java/com/prism/music/`. No Prism implementation code was copied or executed.

Prism ZIPs contain `databases/prism.db`, optional SQLite sidecars and these companion paths:

- `files/library/prism.json` for local playlists and saved albums.
- `files/offline/library.json` for synced bookmarks.
- `files/offline/pages/<id>.json` for cached playlist membership and order.
- `shared_prefs/artist_prefs.xml` for starred artists in its `favorites` JSON string.

Raw database imports cannot recover those companion collections. Listening durations come from `play_events`, never a fabricated duration from `lastPlayed`. Preserve existing Muse metadata and import deduplication. Do not fetch missing data from the network or import credentials/settings, local media or Prism-specific caches. Malformed recognized companion data and external XML entities must fail before merging. Preserve extraction size limits and the 4,096-entry cap; export oversized backups without downloads.

## Artist audience counts

`shared/src/jvmSharedTest/resources/youtube/artist-counts/*.json` contains 27 signed-out WEB_REMIX artist header captures from 2026-11-15. They retain only `subscriberCountText`, `longSubscriberCountText` and `monthlyListenerCount` under their original header paths, including text runs and accessibility labels. No cookies, account data, visitor data, menus or track bodies were saved.

To refresh, POST to `https://music.youtube.com/youtubei/v1/browse?prettyPrint=false` with browse ID `UC0C-w0YjGpqDXGB8IHb662A`. Use the pinned InnerTubeX v0.11.7 context: client name `WEB_REMIX`, client version `1.20260707.12.00`, the fixture's explicit `hl` and `gl`, `request.internalExperimentFlags=[]`, `request.useSsl=true` and `user.lockedSafetyMode=false`. Send no cookies. Keep only the three count subtrees and their containing path.

The file names identify the request pairs. They cover en/US, de/DE, fr/FR, es/ES, pt-BR/BR, it/IT, nl/NL, pl/PL, cs/CZ, ru/RU, uk/UA, tr/TR, ar/EG, fa/US, iw/IL, he/IL, hi/IN, bn/BD, th/TH, vi/VN, id/ID, ja/JP, ko/KR, zh-CN/SG, zh-TW/TW, hu/HU and fi/FI. Persian requests with IR and AF returned HTTP 400; fa/US returned Persian text. The supplied probe ID `UCvoQ3TJRxv-g8uPvnz5Nqfg` returned no artist header.

`ArtistAudienceFixturesTest` loads every capture in the shared JVM tests that also run on the Android host, checks both subscriber fields and asserts the displayed count with its app label. It uses no settings or Android APIs.

## Glyphmind dictionary downloads

`shared/src/jvmSharedTest/resources/glyphmind/` contains the unmodified packs pinned by glyphmind 0.3.0:

| Fixture | Release | Bytes | SHA-256 |
| --- | --- | ---: | --- |
| `core.gmd` | [dict-v2](https://github.com/nyxiereal/glyphmind/releases/download/dict-v2/core.gmd) | 706,349 | `0829fe3116cf0b04f490fc249ba552c54b4b203f40cb06aad5280d6264d7adfd` |
| `mandarin.bin` | [dict-v1](https://github.com/nyxiereal/glyphmind/releases/download/dict-v1/mandarin.bin) | 264,352 | `ed3f75c21aadf72819f226ab47d17ccc35166c1acc2e2d0ae1d0801ea77f4fa0` |

The backend wiring tests serve them through Ktor MockEngine and install them in temporary storage. Only test runtimes include these fixtures; production still downloads them on demand.

The Mandarin table combines Unicode Unihan 17.0.0 and houbb/pinyin 0.4.0 data. Core contains romanization lookup tables, Unicode data and the model derived from Tatoeba and FLORES-200. Their attribution and retained license texts are in [glyphmind's bundled notice](../shared/src/commonMain/composeResources/files/licenses/glyphmind/NOTICE.md) and the adjacent `licenses/` directory. Replacing a fixture requires verifying the published pack against glyphmind's pinned manifest. Regenerate core in the Glyphmind repository with its pack builder, then copy `build/dict-packs/core.gmd` only after verifying its size and SHA-256 against `Dictionaries.core`.

## Sendspin vectors

`SendspinCryptoTest` embeds these vectors as hexadecimal text:

| Subject | Source |
| --- | --- |
| X25519 | [RFC 7748](https://www.rfc-editor.org/rfc/rfc7748), section 5.2, and the low-order points of Curve25519 |
| ChaCha20-Poly1305 | [RFC 8439](https://www.rfc-editor.org/rfc/rfc8439), section 2.8.2 |
| CPace | [draft-irtf-cfrg-cpace-21](https://datatracker.ietf.org/doc/draft-irtf-cfrg-cpace/21/) |
| Pairing token and sentinel key | [Sendspin spec at ab78a8f](https://github.com/Sendspin/spec/tree/ab78a8fbfb7d55c72010c25ccbffebe814371fed) |
| Noise KKpsk2 handshakes with both ciphers | `NoiseTests.swift` in [sendspin-mac at 32444d6](https://github.com/Sendspin/sendspin-mac/tree/32444d6efbea3208b9b7b373091ea6c38447a4e9), Apache-2.0 |

They contain no credentials of a real device.
