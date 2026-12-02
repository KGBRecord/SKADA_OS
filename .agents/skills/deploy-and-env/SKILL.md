---
name: deploy-and-env
description: Use when editing CI/release/secrets/site. Safe deploy rules.
---

# deploy-and-env (SKADA OS)

This repo has no Docker, no `.env.example`, no OpenShip and no host ports. "Deploy" here means GitHub Actions: the debug build, the signed release and the `update.json` bot.

## Files

- `.github/workflows/android.yml`: debug build on push to `main` and on PRs; publishes the `prueba` pre-release from `main`.
- `.github/workflows/release.yml`: when `versionName` in `app/build.gradle` changes on `main` (or a `v*` tag), builds the signed APK, creates the tag and Release from `changelogs/X.Y.Z.md`, and updates `update.json`.
- GitHub Pages was removed: there is no `pages.yml` and no Pages site. `site/` is source only.
- The workflows are switched off in the GitHub settings (`disabled_manually`), so a push to `main` runs nothing. Re-enable one with `gh workflow enable <id> -R KGBRecord/SKADA_OS` (list ids with `gh workflow list --all`). Workflows never registered by GitHub (the `wip-*` ones) cannot be disabled and only run on those branches or by hand.
- `pruebas.yml`, `regresion.yml` and about 30 `bloqueNN.yml`: emulator runs; they write to the branches `pruebas`, `licencias` and `*-capturas`.
- `update.json` is read by the app (`Updates.java`) to show the new-version notice, so a wrong value here reaches users.

## Secrets (names only)

GitHub secrets: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. The workflows map them to the Gradle env vars `SKADA_KEYSTORE`, `SKADA_KEYSTORE_PASSWORD`, `SKADA_KEY_ALIAS`, `SKADA_KEY_PASSWORD`. Never print or commit a value, a `.jks`, a `.keystore`, a `.pem` (except `app/src/main/assets/roots.pem`) or `keystore.properties`; `.gitignore` already excludes them.

## Rules

- The release key must stay the same across versions, or users cannot update in place. Do not rotate or regenerate it.
- Do not edit `release.yml`, `update.json` or a version number to "test" something: a push to `main` can publish a real release.
- Do not push to or delete `pruebas`, `licencias` or `*-capturas`; CI owns them. Do not change the default branch, visibility or branch protection unless asked.
- The `licencias` branch holds signed theme licences read by `Lic.java` from `raw.githubusercontent.com/KGBRecord/SKADA_OS/licencias/`. Do not touch it.
- Use subdomains only; the project domain is `skada.kgb-record.cloud` (set in `site/CNAME` and `Updates.SITE_URL`). DNS is configured outside the repo; do not change ingress unless asked.
- CI flow for `main` is the only deploy path; there is no dev/stage/prod split.

## To-fix notes (found, not fixed)

- Hard-coded host ports: none found.
- The GitHub secret names are `KEYSTORE_*` and `KEY_*`, so the rebrand did not require renaming them. If the old `STRADAOS_KEYSTORE*` names are still set on GitHub, they are unused.
- 44 lines in 24 `.github/scripts/*.sh` check `com.skada`, the real package is `cloud.kgb_record.skada` (see `verify-before-done`).
- `docs/fdroid/com.stradaos.launcher.yml` still carries the upstream package name.
