---
title: RN2KMP Changelog
nav: Changelog
description: Published plugin versions and their changes, with links to the compiler, Gradle plugin and Maven Central.
order: 1
---

## 0.3.0

- Generate a browser entry from Kotlin/JS alongside the Android and iOS entries. The same npm package works with [Expo, React Native Web and React DOM](/docs/web/).
- Expo Router can inspect routes that import RN2KMP during server export. Compose mounts in the browser on web. See [Expo Router troubleshooting](/docs/troubleshooting/#expo-native-build-fails-while-exporting-server-routes).

## 0.2.0

- Export read-only `StateFlow` properties and functions with `@ReactNativeFlow`. The generated React hooks observe state from an exported Kotlin instance or a top-level declaration on Android and iOS. [Compiler release](https://github.com/rn2kmp/compiler/releases/tag/0.2.0) · [Gradle plugin release](https://github.com/rn2kmp/gradle-plugin/releases/tag/0.2.0)
- The Pokédex can move list or detail state to Kotlin while keeping the React Native UI and navigation. [Try the demo](/examples/#migration-demo) · [Follow the ViewModel guide](/migration/state-management/)

## 0.1.1

- Android: defer mounting the Compose view until the host is attached, then perform the initial layout with the bounds supplied by Fabric. This fixes `Cannot locate windowRecomposer` when Fabric measures the host during navigation. [Compiler fix](https://github.com/rn2kmp/compiler/pull/2) · [Gradle plugin update](https://github.com/rn2kmp/gradle-plugin/pull/1)

## 0.1.0

- Initial release of the RN2KMP Gradle plugin and compiler. Generate a local React Native package with TypeScript bindings, TurboModules and Fabric components from annotated Kotlin declarations. [Plugin and compiler overview](/docs/how-it-works/)

[Published Gradle plugin versions on Maven Central](https://central.sonatype.com/artifact/dev.rn2kmp/dev.rn2kmp.gradle.plugin)
