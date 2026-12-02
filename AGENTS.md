# AGENTS.md: SKADA OS

Android launcher (home screen) for car head units, a GPL-3.0 fork of StradaOS by lordnordic-debug. Package `cloud.kgb_record.skada`, minSdk 16 (Android 4.1), targetSdk 28, compileSdk 35. Remote `git@github.com:KGBRecord/SKADA_OS.git`, default branch `main`.

## Project map

- `app/src/main/java/cloud/kgb_record/skada/`: all Java (about 73 files). `Main.java` (about 15k lines) is the home screen, settings and dialogs; `Nav`, `LiveMapView`, `OfflineMap`, `Obd*`, `Elm`, `Updates`, `Lic`, `Prem` and the themes (`Faro`, `Carbono`, `Cards`, `Cockpit`, `Aurora`, `Cobalto`) sit next to it.
- `app/src/main/assets/i18n/<lang>.txt`: 12 translation files (13 languages with the Spanish source). Line format `spanish<TAB>translation`.
- `app/src/legacy/`, `app/src/hiddenapi/`: Android 4.x remote-control stubs, compiled into a jar. Not part of the normal source set.
- `site/`: the website source (`index.html`, `i18n.js`, `CNAME` = `skada.kgb-record.cloud`). GitHub Pages was removed, so nothing publishes it.
- `.github/workflows/`, `.github/scripts/`, `.github/tools/mapa/`: CI, emulator scripts, and android.graphics stubs for the map test.
- `docs/`, `changelogs/`, `fastlane/`, `update.json`, `README.md`, `README.es.md`, `CONTRIBUTING.md`, `PRIVACY.md`.

## Commands

Use JDK 21 (`.java-version` for jenv). Set `ANDROID_HOME` or `local.properties` (`sdk.dir=`; the file is git-ignored).

```bash
./gradlew --no-daemon assembleDebug     # builds app/build/outputs/apk/debug/SKADA-<version>-prueba.apk (about 1 min)
python3 .github/scripts/i18n_check.py . # i18n consistency; exit 1 on errors
```

Debug package is `cloud.kgb_record.skada.debug`, label `SKADA OS Prueba`; it installs next to the normal one. There is no `make`, no unit-test task and no lint gate (`lint { abortOnError false }`). Emulator tests (`pruebas.yml`, `regresion.yml`) run on GitHub only. Details: `.agents/skills/verify-before-done/SKILL.md`.

## Standing rules

- Evidence is runtime output (exact command, fresh log, screenshot). A successful build proves only that it compiles. Never claim it works on cars: no real head unit has been tested for SKADA OS. Say what was not verified.
- Back up before changing files, config or server state, so it can be undone; compare after. Never delete without a backup and a file list. Throwaway helpers go to the scratch dir, not the repo; tools the project needs live inside the repo (`.github/tools/`).
- Never print or commit secrets; report env key names only. GitHub secret names are `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.
- Do not start, stop or restart processes the user runs themselves (a dev server, an emulator they opened) unless told for this session.
- "Investigate" means change nothing. "Fix it" means repair now.
- Do everything doable yourself before reporting; ask once, only for a real blocker. When you fix a bug or a rule violation, sweep the whole repo for the same pattern.
- Reports are short, in the language the user writes, separating measured from inferred and listing what was not verified. A background-job notification is not proof of success.
- Update `README.md`, `README.es.md` and this file in the same change when commands or settings change. Everything in the repo is English; `README.es.md` is the one deliberate Spanish file.
- Project documentation for this repo lives in Notion, in English, not in `docs/`. Project page `429f4a11-6e8e-817d-a15e-c7f8df12ab07`, task database `429f4a11-6e8e-8165-bcd4-df8e966fb20d`. Push plans, decisions, status and task changes there in the same change. `docs/` is upstream history: do not add to it.
- Tester only tests, the developer writes code, a lead delegates and never edits. One editor per repo at a time.

## Project rules

- Android 4.1 (API 16) compatibility: any newer API goes behind `if (Build.VERSION.SDK_INT >= ...)`. Java 8 source level with no lambdas, no `java.util.Objects`, no `StandardCharsets`. No Google Play Services (the app must stay installable from F-Droid). Source: `CONTRIBUTING.md`.
- The UI is drawn in code on a 1024x600 "desk" that is scaled (`Main.place()`). Reuse the look of similar screens.
- New app strings are written in Spanish in the code and translated in `i18n/<lang>.txt`; only append lines, keep placeholders (`{}`, `%s`, `%d`, `\n`, `{z}/{x}/{y}`) identical, then run `i18n_check.py`.
- Signing: the release key must stay the same across versions. Do not change `release.yml`, `update.json` or a version number to test something: a push to `main` can publish a real release.
- Never push to or delete the branches `pruebas`, `licencias` or `*-capturas`; CI writes them. `licencias` holds signed theme licences.
- Do not remove the upstream credit or the GPL-3.0 `LICENSE`. The paid-theme mechanism (`Lic`, `Prem`) and the upstream Ko-fi/GitHub Sponsors links are inherited and still in the app; do not delete or retarget them unless the user asks.
- Git over SSH only. `git fetch` and branch from the latest `origin/main` before coding. Never change the default branch, visibility or branch protection unless asked. No extra worktrees or clones without asking.

## Never do

- Do not commit, push, open a PR or merge until the user says so; when they say it explicitly, run the whole chain without asking again.
- No git hook, no `git config` change, no `git add -A` inside a conflict, no bare `--force` (use `--force-with-lease=<branch>:<sha>`), no rewriting a merged branch.
- Do not read or print `.env`, `*.jks`, `*.keystore`, `keystore.properties` or any credential file.
- Do not rely on the emulator gates in `.github/scripts/*.sh` that grep `com.skada`: the real package is `cloud.kgb_record.skada`, so a crash line does not match (to-fix; listed in `verify-before-done`).

## Skills

Local skills live in `.agents/skills/<name>/SKILL.md`. Before the work a skill covers, open its SKILL.md and follow it:
- `commit-pr-standard`: commits, pushes, PR titles/bodies
- `verify-before-done`: what counts as proof that a change works
- `deploy-and-env`: CI, release, secrets, the site
- `docs-standard`: Notion documentation and README upkeep

## Commits and PRs

Before any `git commit`, `git push` or `gh pr create`, load the `commit-pr-standard` skill (`.agents/skills/commit-pr-standard/`) and run
`python3 .agents/skills/commit-pr-standard/scripts/lint_git_msg.py --range origin/main..HEAD` (and `--title "<PR title>"` when opening a PR); the exit code must be 0.
Subject `type(scope): imperative`, at most 72 chars, English only, no agent attribution; do not commit until the user asks.
