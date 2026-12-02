---
name: verify-before-done
description: Use when claiming it works. Needs runtime proof, not build.
---

# verify-before-done (SKADA OS)

An Android launcher for car head units. Nothing here is "done" because it compiled.

## What counts as evidence

Runtime output only: exact command, fresh log, raw result, screenshot. `./gradlew assembleDebug` succeeding proves the Java compiles and packages, nothing else. Never reuse stale output. Say what the check proves and what it does not, and whether a real head unit was tested. A check that never failed is untested: show it failing on bad input.

## Commands (run from the repo root, JDK 21 via `.java-version`)

| Check | Command | Cost |
|-------|---------|------|
| Build | `./gradlew --no-daemon assembleDebug` | about 1 minute; APK in `app/build/outputs/apk/debug/SKADA-<version>-prueba.apk` |
| Inspect the APK | `$ANDROID_HOME/build-tools/35.0.0/aapt2 dump badging <apk>` (package must be `cloud.kgb_record.skada.debug`) | seconds |
| i18n files | `python3 .github/scripts/i18n_check.py .` (exit 1 on a repeated key, a key missing from `en.txt` or different placeholders; missing translations only warn) | seconds |
| Emulator smoke | workflow `pruebas.yml`, run by CI on push to `main` touching `app/**`; script `.github/scripts/smoke.sh <api> <apk> <out>` | CI only |
| Full regression | workflow `regresion.yml`, run by hand before a test build or a release: `gh workflow run regresion.yml --repo KGBRecord/SKADA_OS --ref <branch>` | about 12 minutes, CI only |

`./gradlew lint` exists but `app/build.gradle` sets `abortOnError false`, so a passing lint proves nothing; do not cite it as a gate.

## Rules

- There are no unit tests (`app/src` has only `main`, `legacy`, `hiddenapi`). Do not invent a test command.
- Emulators and the regression script run on GitHub, not on this machine. If you did not run them, write "not run" in the PR `## Not verified`.
- The app targets Android 4.1 (API 16) up to 14. CI covers API 16, 19, 21, 23, 24 and later; a change that uses a newer API must be guarded by `Build.VERSION.SDK_INT`.
- The debug build installs next to the normal one as `SKADA OS Prueba`. `testHook` in `Main.java` opens a screen from an intent (`--es prueba <value>`) and only works in the `.debug` package.
- A real head unit has not been used for SKADA OS yet. Say so; do not claim "works on cars".
- UI changes: drive the real screen (emulator screenshot or device) at the 1024x600 car size, not only the function.

## Known gap to remember

44 lines in 24 files under `.github/scripts/` grep crash output for `com.skada`, but the real package is `cloud.kgb_record.skada`. A crash line does not match, so the "app closed" gate can pass silently. List it as a to-fix; do not rely on those gates until it is fixed.
