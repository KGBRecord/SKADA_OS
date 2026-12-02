<div align="center">
<img src="fastlane/metadata/android/en-US/images/featureGraphic.png" alt="SKADA OS">
<h1>SKADA OS</h1>
<b>A new life for your car's Android screen</b>
<br><br>
<a href="https://github.com/KGBRecord/SKADA_OS/releases"><img src="https://img.shields.io/github/v/release/KGBRecord/SKADA_OS?color=FE3211&label=version"></a>
<a href="https://github.com/KGBRecord/SKADA_OS/releases"><img src="https://img.shields.io/github/downloads/KGBRecord/SKADA_OS/total?color=FE3211&label=downloads"></a>
<img src="https://img.shields.io/badge/Android-4.1%2B-3DDC84?logo=android&logoColor=white">
<a href="LICENSE"><img src="https://img.shields.io/github/license/KGBRecord/SKADA_OS?label=license"></a>
<br><br>
<a href="https://github.com/KGBRecord/SKADA_OS/releases/latest"><img src="https://raw.githubusercontent.com/NeoApplications/Neo-Backup/034b226cea5c1b30eb4f6a6f313e4dadcbb0ece4/badge_github.png" width="200" alt="Get it on GitHub"></a>
<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22cloud.kgb_record.skada%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FKGBRecord%2FSKADA_OS%22%2C%22author%22%3A%22KGBRecord%22%2C%22name%22%3A%22SKADA%20OS%22%7D"><img src="docs/badge_obtainium.png" height="59" alt="Get it on Obtainium"></a>
<br>
<b>🌐 <a href="https://skada.kgb-record.cloud/?lang=en">skada.kgb-record.cloud</a></b> · <a href="README.md">Español</a> · <b>English</b>
</div>

---

> [!NOTE]
> **SKADA OS is a fork of [StradaOS](https://github.com/lordnordic-debug/StradaOS)** by lordnordic-debug, released under **GPL-3.0** (see [LICENSE](LICENSE)). All credit for the original launcher belongs to its author and contributors. This fork is maintained by KGB Record and is not affiliated with the upstream project.

**SKADA OS** is a **free, ad-free, open-source** launcher (home screen) for the Android screens in cars. It installs like any other app, **with no flashing and no changes to the system**, and if you don't like it you remove it and everything is back the way it was. It was built to revive head units that say *"Android 6"* on the box but run Android 4.x inside, and it works on modern screens too.

<p align="center">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/1.png" width="49%">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/2.png" width="49%">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/3.png" width="49%">
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/5.png" width="49%">
</p>

## ✨ What it offers

**On the home screen**
- 🗺️ **Live and offline map:** download your country's map from inside the app (free, from OpenStreetMap) and use it without internet. The arrow moves smoothly with the GPS.
- 🧭 **Turn-by-turn navigation on the map (optional):** search for a place and SKADA OS guides you with voice prompts, reroutes if you go off course, and works offline with the downloaded map (approximate route). It ships turned off: the map button keeps opening Waze or Maps until you choose otherwise.
- 📲 **Android Auto and CarPlay** with one tap: opens your screen's own app, or [Open Headunit](https://github.com/andreknieriem/headunit-revived) over USB.
- 🎵 **Your music:** title, artist and time of what is playing over Bluetooth, with large controls. With Android Auto you also get the album art.
- ⏱️ **Speedometer**, weather, clock and an **oil change reminder**.
- 🚗 **A photo of your vehicle** in its own frame (you can remove the background if you like).
- 🔧 **OBD-II scanner (optional):** with an ELM327 over classic Bluetooth, Wi-Fi or a USB cable, a panel on top of any theme showing temperature, battery and RPM, voice alerts, fault codes explained offline, live charts, optional AI with your own key, and a guide inside the app. It ships turned off.

**Design your home screen**
- **Themes:** Classic (10 colors), **Aurora** and **Cobalto** are free. **Faro** (your car seen from above with the headlights on), **Carbono** (clean cards on a night-blue or light silk background, with your car shown large in 8 colors), **Premium Cards** (three columns of sober cards with a player that hides to enlarge the map) and **Sport Cockpit** (a pill-shaped dashboard with a round sport speedometer and a round map; swipe to enlarge the map) are unlocked with a Ko-fi donation or a one-time GitHub Sponsors contribution, as inherited from upstream: one theme for 5 USD or two for 8 USD. Every theme comes in a dark and a light version.
- Player on the left or on the right, vehicle card shown or hidden, collapsible Android Auto and CarPlay.
- Button bar in **normal, compact or side** layout (with a vertical player for wide screens such as 1280×480).
- **Light, dark or automatic** mode (by schedule, with sunrise and sunset, or following the system).

**Made to fit you**
- Every button on the bar opens the app or function you choose. Hide the apps you don't use.
- 13 languages (Spanish, English, Portuguese, French, Italian, German, Malay, Arabic, Turkish, Chinese, Hungarian, Polish and Russian), km/h or mph.
- Update notices with a QR code. It weighs **about 1.5 MB**.

👉 What's new in each version is in [Releases](https://github.com/KGBRecord/SKADA_OS/releases).

## 📥 Installation

1. Download **`SKADA-x.y.z.apk`** from [Releases](https://github.com/KGBRecord/SKADA_OS/releases/latest) and copy it to the screen (if you use a USB drive, copy it to internal storage first).
2. Turn on **Settings → Security → Unknown sources** and install it.
3. Press **Home** and choose **SKADA OS → Always**. A wizard guides you through the rest.

**Android Auto on screens that don't have it:** install [Open Headunit](https://github.com/andreknieriem/headunit-revived/releases), connect your phone over USB and tap **Android Auto**. In *Settings → Music* turn on Android Auto album art.

## 📋 Compatibility

| Minimum | Tested |
|---|---|
| Android 4.1 (API 16), any landscape screen | Android 4.2 (Autochips AC8227, 1024×600), Android 10 and Android 17 |

These are upstream's test results for StradaOS 2.43, which this fork was branched from. SKADA OS has not been tested on a real head unit yet.

Tried it on another screen? Tell us in an [issue](https://github.com/KGBRecord/SKADA_OS/issues).

## 🛠️ Building from source

Requirements: JDK 21 (a `.java-version` file for [jenv](https://github.com/jenv/jenv) is included), the Android SDK with platform 35 and build-tools 35, and Gradle through the wrapper.

```bash
echo "sdk.dir=/path/to/android-sdk" > local.properties
./gradlew assembleDebug
```

The debug build installs next to the normal one (`cloud.kgb_record.skada.debug`, label "SKADA OS Prueba"). Release signing reads `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS` and `SKADA_KEY_PASSWORD` from the environment; without them the release build is unsigned.

- **Package:** `cloud.kgb_record.skada` · **minSdk** 16 · **targetSdk** 28 · **compileSdk** 35
- The app strings are written in Spanish in the code, and each translation lives in `app/src/main/assets/i18n/<lang>.txt` (format: Spanish, tab, translation).

## ❓ FAQ

<details><summary><b>Why is it called SKADA OS if it's not an operating system?</b></summary>
Because "OS" stands for <b>Open Source</b>. SKADA OS is a launcher: it doesn't replace Android or touch the system, it only changes what you see on the car screen. It is a fork of StradaOS.
</details>

<details><summary><b>The factory menu shows up at power-on, not SKADA OS</b></summary>
Set SKADA OS as your home app: <b>Settings → System → Home screen</b>. If your screen always goes back to its own menu at power-on, turn on <b>"Open SKADA OS at power-on"</b> there.
</details>

<details><summary><b>Why is there no album art with Bluetooth music?</b></summary>
Bluetooth between the phone and the head unit only sends the title, artist and time, not the image. Album art does appear with Android Auto and with music apps installed on the screen.
</details>

<details><summary><b>Bluetooth music cuts out or doesn't play</b></summary>
Leave the Bluetooth app with <b>Home</b>, not Back. Check <b>Settings → Music → Bluetooth audio</b>; the help entry "Bluetooth music cuts out or doesn't show up?" is there too.
</details>

<details><summary><b>The map doesn't load or my location doesn't show</b></summary>
The live map needs internet; the offline map does not. If it says "No GPS signal", check that the head unit's GPS antenna is connected. Long-press the map to see the diagnostics.
</details>

<details><summary><b>How do I stop using SKADA OS?</b></summary>
In <b>Settings → System</b> you can go back to the factory menu or uninstall it. If the screen goes black, restart it (the <b>RES</b> button, or switch the car off and on).
</details>

## 🔒 Privacy

No accounts, no ads, no analytics. Your location is used only on the device. Details in [PRIVACY.md](PRIVACY.md).

## ☕ Support the project

SKADA OS is free and stays free. If it helped you, give this repository a ⭐. Bug reports, ideas and translations are welcome: read [CONTRIBUTING.md](CONTRIBUTING.md).

The donation and sponsor links that still appear inside the app and in some files are inherited from the upstream StradaOS and point to its author, not to KGB Record.

### 👥 Contributors

Thanks to everyone who has contributed code, translations or testing to StradaOS, the project this one is forked from:

<table>
<tr><td align="center"><a href="https://github.com/lordnordic-debug"><img src="https://avatars.githubusercontent.com/u/293109340?v=4&s=80" width="64" height="64" alt="lordnordic-debug"><br><sub>lordnordic-debug</sub></a></td><td align="center"><a href="https://github.com/nothanks91"><img src="https://avatars.githubusercontent.com/u/21056650?v=4&s=80" width="64" height="64" alt="nothanks91"><br><sub>nothanks91</sub></a></td><td align="center"><a href="https://github.com/mryusufcan"><img src="https://avatars.githubusercontent.com/u/36123888?v=4&s=80" width="64" height="64" alt="mryusufcan"><br><sub>mryusufcan</sub></a></td><td align="center"><a href="https://github.com/imccyu"><img src="https://avatars.githubusercontent.com/u/276526105?v=4&s=80" width="64" height="64" alt="imccyu"><br><sub>imccyu</sub></a></td><td align="center"><a href="https://github.com/9M2PJU"><img src="https://avatars.githubusercontent.com/u/991353?v=4&s=80" width="64" height="64" alt="9M2PJU"><br><sub>9M2PJU</sub></a></td></tr>
<tr><td align="center"><a href="https://github.com/MartinDean07"><img src="https://avatars.githubusercontent.com/u/81487973?v=4&s=80" width="64" height="64" alt="MartinDean07"><br><sub>MartinDean07</sub></a></td><td align="center"><a href="https://github.com/darlo-Pl"><img src="https://avatars.githubusercontent.com/u/357112707?v=4&s=80" width="64" height="64" alt="darlo-Pl"><br><sub>darlo-Pl</sub></a></td><td align="center"><a href="https://github.com/Jaacern"><img src="https://avatars.githubusercontent.com/u/135047165?v=4&s=80" width="64" height="64" alt="Jaacern"><br><sub>Jaacern</sub></a></td><td align="center"><a href="https://github.com/gugezhushou789-dotcom"><img src="https://avatars.githubusercontent.com/u/304327512?v=4&s=80" width="64" height="64" alt="gugezhushou789-dotcom"><br><sub>gugezhushou789-dotcom</sub></a></td></tr>
</table>

## 📄 License and credits

[GNU GPL v3.0](LICENSE). Maps © [OpenStreetMap contributors](https://www.openstreetmap.org/copyright), OpenTopoMap and Esri; the offline map uses an adapted reader from [mapsforge](https://github.com/mapsforge/mapsforge) (LGPL-3.0) and maps from [download.mapsforge.org](https://download.mapsforge.org/). Weather: [Open-Meteo](https://open-meteo.com). Android Auto through [Open Headunit](https://github.com/andreknieriem/headunit-revived) (GPL-3.0). QR codes by [Project Nayuki](https://github.com/nayuki/QR-Code-generator) (MIT). Icons from [Material Symbols](https://fonts.google.com/icons) (Apache 2.0).

SKADA OS is an independent project, not affiliated with Google, Apple or any manufacturer. *Android Auto* is a trademark of Google LLC and *CarPlay* of Apple Inc. Do not operate it while driving.
