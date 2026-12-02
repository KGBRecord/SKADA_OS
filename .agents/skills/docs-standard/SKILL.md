---
name: docs-standard
description: Use when documenting work. Notion in English, README upkeep.
---

# docs-standard (SKADA OS)

## Where documentation goes

- Project documentation for this repo is pushed to Notion, in English. Page `429f4a11-6e8e-817d-a15e-c7f8df12ab07`, task database `429f4a11-6e8e-8165-bcd4-df8e966fb20d`. This is the owner's project-specific rule.
- Do not add new files to `docs/`. It holds the upstream StradaOS text (Spanish) as history and is not maintained for SKADA OS. Do not translate it as a side effect of another task.
- The existing Notion page describes an older from-scratch launcher plan, so parts of it are stale. Do not rewrite it as a side effect; add new English sections or tasks, and say in the report which parts are stale. Rewrite it only when the user asks.
- Use the Notion tools through the agent's connector (`notion_fetch`, `notion_update_page`, `notion_create_pages`). After a write, fetch the page again and confirm the text landed, because a timeout can leave an unknown outcome. Mermaid blocks must use plain `["label"]` nodes with no backslash-escaped quotes.

## What to push, in the same change as the code

- A behavior, setting, package, URL or domain change: update the Notion page section that describes it.
- A decision, a blocker or a verification result: add it with the date and what was measured versus inferred.
- Work items: create or update tasks in the task database (parent `NN.00`, subtasks `NN.01`).
- Never put secrets, keystores or tokens in Notion: key names only.

## What stays in the repo

- `README.md` (English) and `README.es.md` (Spanish translation), `AGENTS.md`, `CONTRIBUTING.md`: update them in the same change when commands, scripts or settings change, then re-read for stale counts (languages: 13, minSdk 16, targetSdk 28, compileSdk 35).
- When build or verify commands change, update `AGENTS.md` and the `verify-before-done` skill. When CI or release steps change, update `deploy-and-env`.
- App strings are not documentation: they live in `app/src/main/assets/i18n/*.txt` and follow `CONTRIBUTING.md`.
