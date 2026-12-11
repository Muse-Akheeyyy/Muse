# Local helpers

Optional Windows PowerShell scripts for the maintainer's workspace. CI never runs them and
nothing in the build needs them; they exist so the setup around the repository survives a
machine change.

[AGENTS.md](../../AGENTS.md#builds-run-on-github) still applies: CI is the only verification,
and `gradle.ps1` and `build-release.ps1` must not be run except to reproduce a failure that
CI already reported. They are checked in for reference, not as a way to build.

| Script | Purpose |
| --- | --- |
| `gradle.ps1` | Runs Gradle with a Temurin 25 that satisfies the daemon criteria, because `JAVA_HOME` on the maintainer's machine points at 17. |
| `build-release.ps1` | Pre-tag smoke build signed with the local keystore. The published artifact is the one CI builds from the tag. |
| `update-all.ps1` | Fast-forwards every clone in the workspace beside this repository and updates the app's submodules. |

They expect the clones to sit side by side, with the release keystore in a `signing/` folder
next to the repository root:

```
workspace/
├── Metrolist/          this repository
├── muse-site/
├── signing/            muse-release.jks and key.properties, never committed
└── .github/
```

`build-release.ps1` reads `signing/key.properties` for `storeFile`, `storePassword`, `keyAlias`
and `keyPassword`. Point `-SigningDir` at a different folder if yours is elsewhere.
