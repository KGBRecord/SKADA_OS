<div align="center">
<img src="fastlane/metadata/android/en-US/images/featureGraphic.png" alt="SKADA OS">
<h1>SKADA OS</h1>
<b>A free, ad-free, open-source launcher for the Android screen in your car.</b>
<br><br>
<img src="https://img.shields.io/badge/Android-4.1%2B-3DDC84?logo=android&logoColor=white">
<a href="LICENSE"><img src="https://img.shields.io/github/license/KGBRecord/SKADA_OS?label=license"></a>
<br><br>
<b>English</b> · <a href="README.es.md">Español</a> · <a href="https://skada.kgb-record.cloud/">skada.kgb-record.cloud</a>
</div>

---

> [!IMPORTANT]
> **Project status.** SKADA OS is a fork of [StradaOS](https://github.com/lordnordic-debug/StradaOS) 2.43.0, rebranded and under active change. There is **no stable release yet** and it has **not been tested on a real head unit**. A test build is published; treat it as such.

## What it is

A launcher (home screen) for car head units that run Android. It installs like any app, with **no flashing and no system changes**. Remove it and the screen is back to how it was. It supports Android 4.1 and newer, so it also fits older units whose box says a newer version than what runs inside.

<p align="center">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="49%">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="49%">
</p>
<p align="center"><sub>Screenshots come from upstream StradaOS 2.43. The SKADA OS look is not in the app yet (see <a href="#roadmap">Roadmap</a>).</sub></p>

## Features

**Home screen**
- Live map and an **offline map** (OpenStreetMap, downloaded from inside the app), with optional turn-by-turn navigation and voice prompts. Navigation ships off.
- Android Auto and CarPlay buttons. They open your screen's own app, or [Open Headunit](https://github.com/andreknieriem/headunit-revived) over USB.
- Now playing (title, artist, time) from Bluetooth or a music app, with large controls.
- Speedometer, weather ([Open-Meteo](https://open-meteo.com)), clock and an oil-change reminder.
- A photo of your vehicle in its own frame.
- Optional **OBD-II** panel through an ELM327 (classic Bluetooth, Wi-Fi or USB): live values, fault codes explained offline, charts, voice alerts. Ships off.

**Look and layout**
- Themes: Classic, **Aurora** and **Cobalto** are free. **Faro**, **Carbono**, **Premium Cards** and **Sport Cockpit** are unlocked by a donation to the upstream author (an inherited mechanism, see [Donations](#donations)). Each theme has a dark and a light version.
- The button bar can be normal, compact or on the side. Every button opens the app or function you choose.
- Light, dark or automatic mode (by schedule, sunrise and sunset, or the system).

**Fit**
- 13 languages: Spanish, English, Portuguese, French, Italian, German, Malay, Arabic, Turkish, Chinese, Hungarian, Polish and Russian. km/h or mph.
- Update notices with a QR code. They can be turned off in *Settings → About*.

## Install

There is no stable release yet. The latest **test build** is the [`prueba` pre-release](https://github.com/KGBRecord/SKADA_OS/releases/tag/prueba), a debug build. It is not rebuilt while CI is switched off, so it can lag behind `main`.

1. Download `SKADA-prueba.apk` and copy it to the screen (to internal storage, not the USB stick).
2. Allow **Unknown sources** in the system settings and install it.
3. Press **Home**, choose **SKADA OS** and **Always**. A wizard covers the rest.

It installs **next to** a normal build: package `cloud.kgb_record.skada.debug`, label *SKADA OS Prueba*.

**Android Auto on screens without it:** install [Open Headunit](https://github.com/andreknieriem/headunit-revived/releases), connect your phone over USB and tap **Android Auto**.

## Compatibility

| Minimum | Reported by upstream for StradaOS 2.43 |
|---|---|
| Android 4.1 (API 16), landscape screen | Android 4.2 (Autochips AC8227, 1024×600), Android 10, Android 17 |

Those results belong to upstream. **SKADA OS itself has not been run on a head unit or an emulator by the maintainers.** If you try it, please open an [issue](https://github.com/KGBRecord/SKADA_OS/issues) with your screen model and Android version.

## Roadmap

- **New look.** A rounded, frosted-glass design (theme "Dusk") and a boot animation with the red KGB Record mark have been designed as an HTML mock. They are **not** in the app yet and will be ported into the Java code base after the design is approved.
- Publish signed releases. CI is switched off in the repository settings for now, and GitHub Pages was removed: the website source in `site/` is not published.
- Test on real hardware.

## Build from source

You need JDK 21 (a `.java-version` file for [jenv](https://github.com/jenv/jenv) is included), the Android SDK with platform 35 and build-tools 35. Gradle comes with the wrapper.

```bash
echo "sdk.dir=/path/to/android-sdk" > local.properties   # git-ignored
./gradlew --no-daemon assembleDebug
# app/build/outputs/apk/debug/SKADA-<version>-prueba.apk

python3 .github/scripts/i18n_check.py .                  # translation consistency
```

A successful build only proves it compiles. Emulator tests are GitHub Actions workflows, which are switched off for now. Release signing reads `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS` and `SKADA_KEY_PASSWORD`; without them the release build is unsigned.

- **Package** `cloud.kgb_record.skada` · **minSdk** 16 · **targetSdk** 28 · **compileSdk** 35
- Java 8 source level: no lambdas, no `java.util.Objects`, no `StandardCharsets`. Any newer API goes behind `Build.VERSION.SDK_INT`. No Google Play Services, so the app stays installable from F-Droid.
- The UI is drawn in code on a 1024×600 "desk" that is scaled (`Main.place()`).
- Strings are written in Spanish in the code. Translations are `app/src/main/assets/i18n/<lang>.txt`, one `spanish<TAB>translation` per line. Keep placeholders (`{}`, `%s`, `%d`, `\n`, `{z}/{x}/{y}`) identical.

```
app/src/main/java/cloud/kgb_record/skada/   all Java (Main.java is the home screen, settings and dialogs)
app/src/main/assets/i18n/                   translations
app/src/legacy, app/src/hiddenapi/          Android 4.x stubs, compiled into a jar
site/                                       website source (not published)
.github/                                    CI and emulator test scripts
```

Contributing: see [CONTRIBUTING.md](CONTRIBUTING.md) (currently in Spanish with an English section for translations).

## FAQ

<details><summary><b>Why "OS" if it is not an operating system?</b></summary>
It stands for <i>Open Source</i>. SKADA OS is a launcher: it does not replace Android, it changes what the car screen shows.
</details>

<details><summary><b>The factory menu shows at power-on, not SKADA OS</b></summary>
Set SKADA OS as the home app in <b>Settings → System → Home screen</b>. If the unit always returns to its own menu, turn on <b>Open SKADA OS at power-on</b> there.
</details>

<details><summary><b>No album art with Bluetooth music</b></summary>
Bluetooth only sends title, artist and time. Art appears with Android Auto and with music apps installed on the screen.
</details>

<details><summary><b>Bluetooth music cuts out</b></summary>
Leave the Bluetooth app with <b>Home</b>, not Back, and check <b>Settings → Music → Bluetooth audio</b>.
</details>

<details><summary><b>The map does not load or my position is missing</b></summary>
The live map needs internet; the offline map does not. If it says "No GPS signal", check the head unit's GPS antenna. Long-press the map for diagnostics.
</details>

<details><summary><b>How do I stop using it?</b></summary>
Go back to the factory menu or uninstall it in <b>Settings → System</b>. If the screen goes black, restart it (the <b>RES</b> button, or switch the car off and on).
</details>

## Privacy

No accounts, no ads, no analytics. Location is used on the device; maps, weather and optional features contact the services listed in [PRIVACY.md](PRIVACY.md) (currently in Spanish).

## Donations

The Ko-fi and GitHub Sponsors links and the theme-unlock mechanism that still appear in the app and in some files are **inherited from StradaOS and go to its author, not to KGB Record**. SKADA OS has no payment channel of its own. If it helped you, a ⭐ on this repository is welcome.

## License and credits

[GNU GPL v3.0](LICENSE).

SKADA OS is a fork of [StradaOS](https://github.com/lordnordic-debug/StradaOS) by lordnordic-debug and its contributors (nothanks91, mryusufcan, imccyu, 9M2PJU, MartinDean07, darlo-Pl, Jaacern, gugezhushou789-dotcom). All credit for the original launcher belongs to them. This fork is maintained by KGB Record and is not affiliated with the upstream project.

Third-party: maps © [OpenStreetMap contributors](https://www.openstreetmap.org/copyright), OpenTopoMap and Esri; the offline map uses an adapted reader from [mapsforge](https://github.com/mapsforge/mapsforge) (LGPL-3.0) and files from [download.mapsforge.org](https://download.mapsforge.org/); weather by [Open-Meteo](https://open-meteo.com); Android Auto through [Open Headunit](https://github.com/andreknieriem/headunit-revived) (GPL-3.0); QR codes by [Project Nayuki](https://github.com/nayuki/QR-Code-generator) (MIT); icons from [Material Symbols](https://fonts.google.com/icons) (Apache 2.0).

SKADA OS is not affiliated with Google, Apple or any manufacturer. *Android Auto* is a trademark of Google LLC and *CarPlay* of Apple Inc. Do not operate it while driving.
