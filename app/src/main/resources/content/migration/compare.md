---
title: Compare React Native to Kotlin Multiplatform migration approaches
nav: Compare approaches
description: Compare RN2KMP, Reakt Native Toolkit, Kotlin/JS, custom native bindings and a rewrite for an existing React Native app on Android and iOS.
order: 2
---

**Start with RN2KMP if you need to keep shipping an existing React Native app while migrating its state and screens to Kotlin Multiplatform.** Use Kotlin/JS if your immediate goal is to share logic that can run in JavaScript. If the team needs a narrowly scoped native integration with its own bridge contract, consider building it with TurboModules and Fabric.

We maintain RN2KMP. This comparison covers Android and iOS apps on the New Architecture and considers capabilities available in published versions as of December 16, 2026. [React Native 0.82](https://reactnative.dev/blog/2025/10/08/react-native-0.82) runs exclusively on the New Architecture. Expo apps need a [development build](https://docs.expo.dev/develop/development-builds/introduction/) to load custom native code.

## Compare the approaches

| Approach | What you can move | What your team maintains | When to choose it |
| --- | --- | --- | --- |
| [RN2KMP](#rn2kmp) | Kotlin logic, screen state and Compose UI, with routes still in React Native. The Gradle plugin generates a package that React Native can autolink. | The Kotlin port, the native build and both implementations during rollout. | Ship the migration in stages on the New Architecture. |
| [Reakt Native Toolkit](#reakt-native-toolkit) | Kotlin modules and Flow hooks, with experimental Compose hosting. | Manual module registration on both platforms, plus compatibility with newer React Native versions. | Relevant to teams with an existing toolkit integration. For a new migration, choose an approach with documented New Architecture support on both platforms. |
| [API contract generation](#api-contract-generation) | Share Kotlin backend model shapes through Zod schemas, or generate a TypeScript client from OpenAPI. | The API contract, code generation, and any runtime checks you enable. Network calls stay in TypeScript. | Align models or generate an SDK while keeping the existing React Native network layer. |
| [Kotlin/JS](#kotlin-js) | JS-compatible Kotlin logic, with the current React Native UI and routes. | A Kotlin/JS target and a separate integration if you later move the UI. | Share models, validation or services while keeping the UI in React Native. |
| [Custom TurboModules and Fabric](#custom-turbomodules-and-fabric) | Native Kotlin logic or Compose views through bindings you define. | TypeScript contracts, Android and iOS glue, compatibility and lifecycle tests. | You need control of the bridge and can maintain it across both platforms. |
| [Full rewrite](#full-rewrite) | The entire app, including its UI, app entry points and navigation. | A second app until cutover, plus upgrade and data continuity tests. | The app has a well-understood scope and the team can fund a separate build until it is ready to replace the current one. |

## RN2KMP

With a compatible KMP module and a React Native app that already builds, the [quickstart is designed for under five minutes of initial bridge setup](/docs/installation/). Apply the Gradle plugin, configure the generated package location, then generate and install the package in the React Native app. The plugin configures KSP and generates the native package for React Native autolinking. Dependency downloads and the first native rebuild have their own timing.

The [RN2KMP migration skill](/skills/) gives Claude Code or Codex the setup commands, working export examples and a verification checklist. An agent can wire the integration into your project, then use the same workflow to migrate a function, a screen's state or a Compose screen and check it on Android and iOS.

[RN2KMP generates a React Native package](/docs/installation/#generate-and-install-the-package) from annotated Kotlin declarations. [Version 0.2.0](https://github.com/rn2kmp/compiler/releases/tag/0.2.0) adds typed hooks for read-only `StateFlow`, so a [Kotlin ViewModel can own loading, results and retries](/migration/state-management/) while React Native still renders the screen. The same route can later host a Compose component and [handle its navigation events in React Native](/migration/navigation/).

You get generated TurboModules and Fabric bindings for Android and iOS. Your team ports the screen behavior, rebuilds both native apps, and verifies the layers that coexist during rollout. When the remaining routes are ready to move, use the [React Native removal guide](/migration/removing-react-native/) to plan the final cutover.

## Reakt Native Toolkit

The latest [published version, `v0.22.0`](https://github.com/voize-gmbh/reakt-native-toolkit/releases/tag/v0.22.0), dates to November 2025 and has no documented New Architecture support covering both Android and iOS. In October 2025, [voize said it did not plan to update the toolkit for newer React Native versions](https://github.com/voize-gmbh/reakt-native-toolkit/issues/107#issuecomment-3412768940). For a new migration on the current React Native or Expo stack, RN2KMP provides a published New Architecture integration.

The [toolkit documentation](https://github.com/voize-gmbh/reakt-native-toolkit#readme) explains its generated native modules and Flow hooks, and labels Compose view hosting experimental. Its setup asks you to configure KSP and register generated modules in both hosts. On Android you [add the generated module to a React package](https://github.com/voize-gmbh/reakt-native-toolkit#register-generated-android-module) and register the package with the host. On iOS you [add the module to the React Native delegate](https://github.com/voize-gmbh/reakt-native-toolkit#register-generated-ios-module). If your app already uses it, check what that integration needs through your next React Native upgrade.

## API contract generation

[Zodable](https://github.com/zodable/zodable) generates Zod schemas and inferred TypeScript types from Kotlin data classes annotated with `@Zodable`. A React Native app can use those schemas to validate API data at runtime while keeping its TypeScript network layer.

If your API already publishes an OpenAPI specification, [OpenAPI Generator can generate a TypeScript client backed by Axios](https://openapi-generator.tech/docs/generators/typescript-axios/). TypeScript types check your code at compile time. Validation of the actual response depends on the generator and its configuration. For example, [Hey API's Zod plugin](https://heyapi.dev/docs/openapi/typescript/plugins/zod) can generate schemas from the same spec for runtime validation.

Contract generation can be a first step when the longer-term goal is to move API calls to Kotlin. With RN2KMP, you can have Ktor make the request and Kotlin handle deserialization and typed models, then expose the result to the existing React Native screen. The [Pokédex demo](/examples/#migration-demo) shows the Kotlin network layer running under a React Native screen.

## Kotlin/JS

[Kotlin/JS](https://kotlinlang.org/docs/js-overview.html) compiles shared Kotlin code into JavaScript that the React Native app can import. The [HenryQuan prototype](https://github.com/HenryQuan/react-native-kmp-migration) shows this for shared services and models using Ktor and kotlinx.serialization.

This works well if React Native will continue to own the UI and your chosen libraries support the JS target and runtime. If you also plan to move screens to Compose or call platform APIs from native Kotlin, plan how to integrate those layers separately.

## Custom TurboModules and Fabric

A custom bridge suits an app with a small number of native entry points or specific requirements for data transfer, lifetimes or packaging. Use [TurboModules and Codegen for native calls and Fabric for native UI](https://reactnative.dev/docs/native-platform). A tool such as [Nitro Modules](https://nitro.margelo.com/docs/getting-started/what-is-nitro) can help with native bindings.

Your team still defines the TypeScript contracts, connects them to KMP on Android and iOS, and maintains the bridge as the host and the shared module evolve. Price that work alongside the logic or screens you need to port.

## Full rewrite

A separate KMP app gives the team freedom to design its architecture and navigation together. This can suit a small app with a bounded feature set and a clear cutover date. While both apps are in development, features or fixes may need to land twice.

Before replacing the live app, rehearse [upgrading from the existing store build](/migration/removing-react-native/). Verify account sessions, local data, notifications and deep links on both platforms.

## Try one screen before committing to the migration

In the [Pokédex demo](/examples/#migration-demo), choose **React Native** and **Kotlin (StateFlow)** for the detail screen. The detail uses Ktor, while Expo Router still opens and closes the same route. Open a Pokémon, go back, and open another. Then switch the detail to **KMP (Compose)** and repeat the flow. Use the same sequence on a [representative screen in your own app](/migration/planning/) to see which layers you want to move and what remains to test.
