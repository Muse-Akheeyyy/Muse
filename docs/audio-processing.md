# Audio processing

## Equalizer and gain

MetroEQ uses shared profiles and DSP under `shared`. Android applies those profiles through its PCM path. Apply crossfade gain after silence skipping and tempo processing.

MetroEQ band gains and AutoEQ imports support -30 to +30 dB. The separate output preamp supports -12 to +12 dB. Peak protection saturates isolated peaks before they drive the short-term envelope, reducing gain reduction for brief transients. A rolling pre-clip overload fraction spans waveform cycles: sustained periodic overload drives full limiter gain reduction while isolated transients do not, and the limiter releases gradually after the hold. Out-of-range float PCM is saturated per frame even with unity EQ, so buffer boundaries do not change nearby valid peaks. Identity EQ absorbs isolated overshoot continuously without changing in-range samples, while sustained overload and an existing release still apply limiter gain. Presets provide immediate profiles including Commute for transit clarity, Loudness, Pop, Electronic, Acoustic, Rock, Vocal, Treble boost and Bass boost. The graph shows the full band range plus preamp and holds its scale during a drag. Frequency edits stay within 20 Hz to 20 kHz, or the lower sample-rate ceiling, and stop at neighbouring bands. The editor lists bands by frequency while retaining their storage indices for reset and DSP history. Enabling MetroEQ retains the selected profile and live edits, or selects Flat when no profile is selected.

- Android uses Media3 audio processors and PCM16. Outside Mix, eligible compressed streams can offload when software effects, normalization boost, tempo, pitch and meter use do not require PCM. Normalization attenuation applies through output volume. Opus defers to `MediaCodecAudioRenderer` when the audio sink supports Opus offload, and uses in-process `LibopusAudioRenderer` for PCM decoding otherwise. While started, that renderer ignores per-frame decoder callbacks and relies on Media3's dynamic scheduling, which wakes the playback loop before queued audio runs out. libopus builds as fixed point on armeabi-v7a, where float-to-PCM16 conversion through bionic's `lrintf` dominated decode time; arm64 keeps the float build. Idle PCM16 equalizer and normalization processors pass input buffers through without copying. An output error, a playback stall or a Media3 reset of a stalled offloaded track disables offload, recovers on PCM, and keeps offload off until the device's system build fingerprint changes.

PCM16 bypasses DSP when filters and gains are at unity and the limiter has finished releasing. Re-enabling a skipped band clears its stale filter history.

Android's System equalizer opens the installed audio-effects panel for the current audio session. The primary player, preloads and ordinary stream replacements share one session ID, so system effects stay attached across track changes and crossfades. Xiaomi devices retain a separate session for a next track prepared in its own player, as for crossfades and videos. HyperOS can stall a shared session after a muted track idles on it for about a minute in the background. On Xiaomi, the preload's ID becomes the current session when it is promoted, so that handoff sends one open and one close notification and may require reopening the system equalizer. Gapless playlist transitions keep the same session on all devices. The session stays open until its last attached player releases. Bluetooth stuck-output recovery prepares a fresh ID and adopts it after a successful handoff, with one close and one open notification. A failed replacement leaves the current session unchanged. MetroEQ and normalization still process PCM separately for each player. Panel availability depends on the device and route. Changing hardware audio processing requires restart because the sink reads it at construction.

On Android, a system equalizer can control volume for the whole audio session. When both players output PCM16, `PcmCrossfade` applies each fade to the samples before they reach AudioTrack, whether or not the players share a session. The gain accounts for audio already queued for playback. Between progress updates, the playback thread moves both gains along the outgoing track's playout position. The fade therefore keeps moving while the main thread is busy, and holds while playback is paused or the outgoing track is stalled. A paused preload queues one silent frame so Media3 can report readiness. The remaining samples wait until the player knows whether to fade in or start at full volume. If either output is not PCM16, both players ramp their volume from the main thread instead.

A PCM preload on an offloaded session can move its effect chain away from the playing track. When offload is requested or the current AudioTrack is still offloaded, Android skips separate-player next-track preloads that would share that session. The queue prepares the next track when playback advances instead. An existing shared-session secondary player keeps the primary on PCM until that secondary player releases. Gapless playlist preloads and Xiaomi's separate-session preloads remain available.

## Android Mix

Mix queues use `MediaCodecAudioRenderer` for both Opus and AAC, because a change of renderer between two songs cuts the blend. `LibopusCodecAdapter` puts the bundled libopus behind that renderer, so Opus still decodes in the app's own process. The platform Opus decoder wakes several processes for every 20 ms packet, which made playback with Mix cost about six times the CPU. Song analysis decodes with the same `OpusPcmDecoder`. AAC and x86 devices use the platform codec. Mix queues disable offload, encoded passthrough and both silence skipping modes. Media3 trims the decoded audio, duplicates mono into stereo and converts high-resolution PCM to PCM16. The splice applies per-song normalization at the decoder's output rate. A separate Sonic resampler holds the AudioTrack at the first stream's rate before EQ and playback speed processing.

The sink requests at least one second of stereo PCM buffer space so queued audio can play while Media3 replaces the decoder. At a nonzero Mix entry, the renderer discards Opus and AAC packets starting more than 200 ms before the entry. This leaves room for 80 ms of decoder history even if a 120 ms Opus packet crosses the cutoff. Buffer capacity alone does not guarantee that the next decoder will finish in time. See [Android track transitions](playback.md#android-track-transitions).

## Tempo and pitch

Keep speed and pitch independent. Android uses the software path when pitch requires it.

Pitch changes must reach both players during a crossfade. HLS cannot apply pitch-changing presets. Device Connect sends pitch only to peers advertising support; see [compatibility](device-connect.md#compatibility-and-queues).

## Silence and recovery

Android detects sustained silence before compressing it. Preserve the removed-frame accounting in playback clocks. Android instant silence skipping uses a separate detector and seek path; disabling it must stop detection work without changing ordinary PCM output.

Recovery budgets span replacement players. Preparing a candidate does not reset the budget. Preserve the current position and playback intent, and keep a warm candidate muted until promotion. Intentional crossfades retain their overlap and gain ramps.

Android Bluetooth recovery observes the actual AudioTrack route and available output signals. Pauses, buffering, muted output and transitions defer recovery. Do not infer audible failure from source silence or missing Bluetooth permission. Validate route recovery on real hardware.

With the screen off, Android drops the volume keys unless a media session reports playback or the music stream is active. When "Pause when media is muted" pauses playback, `keepVolumeKeysActive` therefore loops a silent static AudioTrack for up to 10 minutes while the session stays paused. A playback command, audio focus loss, unplugged headphones, or a cast, Device Connect or guest session ends the loop and cancels the resume. After 10 minutes only the loop ends, so raising the volume with the screen on still resumes playback.

## Meter

The shared 18-band meter captures PCM only while the MetroEQ page is visible. Analysis runs outside the audio callback. Hiding the page or its window stops capture and analysis and clears display state. While paused, levels decay to zero and the update loop stops. Playback and visibility changes restart updates immediately. Preserve stereo energy when combining channels.

## Verification

Run affected [platform checks](checks.md#platform-checks). Check audible output on each affected route with effects on and off, speed/pitch changes, silence skipping, crossfade and interruption. Backend tests cannot verify offload or Bluetooth output on devices.

On a Pixel, enable a noticeable system equalizer preset and change tracks manually and at EOF, with crossfade on and off and with video playback enabled. The effect should remain active without reopening its panel. While an offload-compatible track plays, queue a video and confirm the effect stays active before the boundary and the video starts when playback advances. With a PCM video preload ready, disable software effects and confirm the primary stays on PCM until the preload releases. On Xiaomi with HyperOS, leave a crossfade or video preload waiting in the background for more than a minute and confirm the current track keeps playing. Cancel a silent preload on either device and confirm the current effects session stays open.
