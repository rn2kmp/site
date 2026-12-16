---
title: React Native to Kotlin Multiplatform Migration Guide
nav: Overview
description: Move logic, components and screens to Kotlin Multiplatform in increments while keeping the app releasable.
order: 1
---

Start with one slice that you can ship on its own. During coexistence, React Native keeps the global router and Compose runs inside existing routes. Keep a rollback path until each slice has proven itself.

## Choose what to move first

[Compare the migration approaches](/migration/compare/) to decide how to move Kotlin logic, state or UI into your existing app.

- [Planning](/migration/planning/) helps you pick the first slice, inventory dependencies and write the behavior checklist.
- [Business logic](/migration/business-logic/) moves a function or data call while the existing React Native UI stays in place.
- [State management](/migration/state-management/) moves screen-owned state to a Kotlin ViewModel while keeping the React Native UI.
- [Components](/migration/components/) moves a piece of UI inside an existing screen.
- [Screens](/migration/screens/) replaces a route’s UI and covers rollout and rollback.

## Keep the app working across both stacks

- [Navigation](/migration/navigation/) covers routes, back behavior, deep links and Fabric callbacks.
- [Removing React Native](/migration/removing-react-native/) covers the final cutover, including upgrades for existing installations.

## Try the workflow

Run the [Pokédex demo](/examples/#migration-demo) to choose UI, state and networking for the list and detail. Use the [technical setup](/docs/getting-started/) to wire your own app, or [install the migration skill](/skills/) if you work with Claude Code or Codex.
