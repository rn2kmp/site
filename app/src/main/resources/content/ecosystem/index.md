---
title: React Native Library Alternatives for Kotlin Multiplatform
nav: Overview
description: Find Kotlin Multiplatform alternatives for React Native dependencies, including Axios, VisionCamera, storage, state and navigation.
order: 1
---

Before moving an existing screen to Kotlin Multiplatform, list the dependencies it uses and the features it actually
needs from each one. The options below solve similar problems. Check the platform coverage and the behaviour your app
relies on before you switch.

| React Native dependency | Kotlin or Compose option | What to check first |
| --- | --- | --- |
| Axios | [Ktor Client](/ecosystem/networking/) | JSON models, auth, error handling and cancellation. |
| React Native VisionCamera | [KMP Vision Camera](/ecosystem/camera/) | Permissions, capture, orientation and any frame processors or add-ons. |
| AsyncStorage | [Multiplatform Settings or DataStore](/ecosystem/storage/) | Existing keys, defaults and how to migrate data from an installed app. |
| Reanimated | [Compose animation APIs](/ecosystem/animations/) | Gestures, interruption, layout and transitions owned by the router. |
| i18next / react-i18next | [Compose resources and native locale declarations](/ecosystem/localization/) | Translation coverage, the host’s app language list and matching locale behavior during rollout. |
| Switches, alerts, sheets and other platform controls | [Calf adaptive UI](/ecosystem/ui/) | Platform appearance, ownership, interaction parity and Kotlin/Compose compatibility. |
| Chart libraries | [KoalaPlot](/ecosystem/charts/) | Chart types, axis formatting, touch and browser interactions. |
| Zustand | [StateFlow and a ViewModel](/migration/state-management/) | Where the state lives, who can write to it and whether you need persistence. This is a pattern rather than a single library. |
| React Navigation | [Navigation Compose](https://kotlinlang.org/docs/multiplatform/compose-navigation.html) when the Kotlin app takes over routing | During coexistence, [keep global navigation in React Native](/migration/navigation/). Preserve route parameters, deep links and back behaviour at cutover. |

## Decide what to keep during the pilot

For each dependency, choose whether to keep it on the React Native side, replace it within the migrated screen, or
leave the screen for a later release. The smallest useful step is often to keep services such as auth or storage in
the host and pass the new screen the data it needs through props. Keep one owner for writes while both
implementations are available.

For a replacement, record the features in use, the supported platforms, any permissions or data migrations and a
short acceptance test. Try the test on both platforms before making the replacement the default.

[Back to choosing a first screen](/migration/planning/#choose-the-first-screen)
