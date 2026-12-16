---
title: RN2KMP Agent Skills
nav: Skills
description: Give Claude Code or Codex a workflow for moving screen state to Kotlin or UI to Compose while keeping the React Native route.
---

## Install

From the React Native project you want to migrate, run:

```bash
npx skills add rn2kmp/skills
```

## Migrate a screen

Invoke `/react-native-to-kmp` in Claude Code or `$react-native-to-kmp` in Codex, then describe one screen and the behavior you want to preserve:

> Move the order detail screen to Compose Multiplatform. Keep the existing React Native route and let us switch back to the original screen during rollout.

For a [state-only migration](/migration/state-management/), ask the agent to keep the current UI.

> Move the order detail state to a Kotlin ViewModel with StateFlow. Keep the React Native route and UI, and verify loading, errors, retries and navigation on iOS and Android.

For a plan before any code changes, ask the agent to identify the first screen, its dependencies, the rollback path, and the checks to run. When implementing a migration, the skill covers Gradle setup, generated bindings, the existing route, and comparing both versions on Android and iOS where available.

For a localized screen, follow the [localization migration checklist](/ecosystem/localization/) to keep the host and Compose in the same language.

[Read the skill source](https://github.com/rn2kmp/skills/blob/main/skills/react-native-to-kmp/SKILL.md) · [Run the Pokédex migration demo](/examples/#migration-demo)
