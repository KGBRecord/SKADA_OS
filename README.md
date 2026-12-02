<!--
  SKADA OS README.

  IMAGES TO FILL LATER: search for "TODO-IMG". Store the files in .github/readme/ (not in docs/, which is upstream history)
  and replace each placeholder with the real file. Keep README.es.md in step.
    TODO-IMG banner      1280x640   SKADA OS banner (the one in fastlane/ is still the StradaOS one)
    TODO-IMG home-night  1600x900   Home, night
    TODO-IMG home-day    1600x900   Home, day
    TODO-IMG apps        1600x900   All apps
    TODO-IMG settings    1600x900   Settings
    TODO-IMG boot        gif/webm   Boot animation with the red KGB Record mark
-->

<p align="center">
  <!-- TODO-IMG banner: <img src=".github/readme/banner.png" alt="SKADA OS" width="720"> -->
</p>

<h1 align="center">SKADA OS</h1>

<p align="center">
  A launcher for the Android screen in your car.<br>
  Free, no ads, open source. Android 4.1 and newer.
</p>

<p align="center">
  <a href="LICENSE">GPL-3.0</a> ·
  <a href="#status">Status</a> ·
  <a href="#install">Install</a> ·
  <a href="#build">Build</a> ·
  <a href="README.es.md">Español</a>
</p>

---

## Status

| Item | Now |
|---|---|
| Stage | **Pre-alpha.** A fork of [StradaOS](https://github.com/lordnordic-debug/StradaOS) 2.43.0, renamed. The new look is not in the app yet. |
| Releases | None. One test build: the [`prueba`](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba) pre-release. |
| Tested on | Nothing yet. No head unit and no emulator run by the maintainers. |
| CI | Switched off for now. |
| Website | None. `site/` is source only. |

## Preview

<!-- TODO-IMG: replace this block with the real screenshots -->

| Home, night | Home, day |
|---|---|
| _screenshot pending_ | _screenshot pending_ |

| All apps | Settings |
|---|---|
| _screenshot pending_ | _screenshot pending_ |

The design target is flat and matte, rounded, no glass. It exists as an HTML mock and has not been ported to the Android code. See [Roadmap](#roadmap).

## What you get

| Area | Included |
|---|---|
| Home | Now playing with large controls, clock, weather, speedometer, oil-change reminder, photo of your car |
| Map | Live map and offline map (OpenStreetMap), optional voice navigation (off by default) |
| Phone link | Android Auto and CarPlay buttons, through your screen's own app or [Open Headunit](https://github.com/andreknieriem/headunit-revived) |
| Car data | Optional OBD-II panel through an ELM327 over Bluetooth, Wi-Fi or USB (off by default) |
| Themes | Classic, Aurora and Cobalto are free. Four more are locked behind a donation to the upstream author, see [Donations](#donations) |
| Layout | Normal, compact or side button bar. Every button opens the app you choose |
| Modes | Light, dark or automatic |
| Languages | 13: es, en, pt, fr, it, de, ms, ar, tr, zh, hu, pl, ru. km/h or mph |

## Install

> [!WARNING]
> Test build, not a stable release. It has not been run on a real head unit.

1. Download `SKADA-prueba.apk` from the [`prueba` pre-release](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba). It may lag behind `main` while CI is off.
2. Copy it to the screen's internal storage. Allow **Unknown sources**. Install.
3. Press **Home**, pick **SKADA OS**, then **Always**.

It installs next to a normal build: package `cloud.kgb_record.skada.debug`, label *SKADA OS Prueba*. To go back, use **Settings → System** in the app, or uninstall it.

Reported by upstream for StradaOS 2.43 (not SKADA OS): Android 4.2 on an Autochips AC8227 at 1024×600, Android 10, Android 17. Minimum is Android 4.1, landscape. If you try it, open an [issue](https://github.com/KGBRecord/SKADA_OS/issues) with the screen model and Android version.

## Roadmap

- [x] Fork StradaOS, rename to SKADA OS, new package `cloud.kgb_record.skada`
- [x] Debug build compiles (JDK 21)
- [ ] Approve the new design (rounded, flat, matte; night and day; landscape, portrait, square)
- [ ] Port the design and the red KGB Record boot animation to the Java code
- [ ] Run on a real head unit
- [ ] Switch CI back on, then publish a signed release

## Build

```bash
# once: point Gradle at the Android SDK (file is git-ignored)
echo "sdk.dir=/path/to/android-sdk" > local.properties

# build; the APK lands in app/build/outputs/apk/debug/
./gradlew --no-daemon assembleDebug

# check translations
python3 .github/scripts/i18n_check.py .
```

Needs JDK 21 (`.java-version` for [jenv](https://github.com/jenv/jenv)) and Android SDK platform 35 with build-tools 35. A green build only shows it compiles. Release signing reads `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS`, `SKADA_KEY_PASSWORD`; without them the release is unsigned.

| Setting | Value |
|---|---|
| Package | `cloud.kgb_record.skada` |
| SDK | min 16 · target 28 · compile 35 |
| Language | Java 8: no lambdas, no `java.util.Objects`, no `StandardCharsets`. Newer APIs go behind `Build.VERSION.SDK_INT` |
| Dependencies | No Google Play Services, so it stays installable from F-Droid |
| UI | Drawn in code on a 1024×600 desk that is scaled (`Main.place()`) |
| Strings | Written in Spanish in code. Translations in `app/src/main/assets/i18n/<lang>.txt`, one `spanish<TAB>translation` per line. Keep `{}`, `%s`, `%d`, `\n`, `{z}/{x}/{y}` identical |

```
app/src/main/java/cloud/kgb_record/skada/   all Java (Main.java: home, settings, dialogs)
app/src/main/assets/i18n/                   translations
app/src/legacy/  app/src/hiddenapi/         Android 4.x stubs
site/                                       website source, not published
.github/                                    CI workflows and test scripts
AGENTS.md  .agents/skills/                  rules for coding agents
```

Contributing: [CONTRIBUTING.md](CONTRIBUTING.md) (Spanish, with an English section for translations).

## Privacy

No accounts, no ads, no analytics. Location stays on the device. Maps, weather and optional features call the services listed in [PRIVACY.md](PRIVACY.md) (Spanish).

## Donations

The Ko-fi and GitHub Sponsors links and the theme-unlock mechanism in the app are **inherited from StradaOS and pay its author, not KGB Record**. SKADA OS has no payment channel. A ⭐ on this repo is welcome.

## License and credits

[GPL-3.0](LICENSE). A fork of [StradaOS](https://github.com/lordnordic-debug/StradaOS) by lordnordic-debug and its contributors: nothanks91, mryusufcan, imccyu, 9M2PJU, MartinDean07, darlo-Pl, Jaacern, gugezhushou789-dotcom. Maintained by KGB Record, not affiliated with upstream.

Maps © [OpenStreetMap contributors](https://www.openstreetmap.org/copyright), OpenTopoMap, Esri · offline reader adapted from [mapsforge](https://github.com/mapsforge/mapsforge) (LGPL-3.0) · weather by [Open-Meteo](https://open-meteo.com) · [Open Headunit](https://github.com/andreknieriem/headunit-revived) (GPL-3.0) · QR by [Project Nayuki](https://github.com/nayuki/QR-Code-generator) (MIT) · icons from [Material Symbols](https://fonts.google.com/icons) (Apache 2.0).

Not affiliated with Google, Apple or any car maker. *Android Auto* is a trademark of Google LLC, *CarPlay* of Apple Inc. Do not use it while driving.
