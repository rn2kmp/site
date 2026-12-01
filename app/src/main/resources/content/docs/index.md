---
title: Documentation
nav: Overview
description: The commands, settings and reference for the rn2kmp Gradle plugin and compiler.
order: 1
---

The documentation covers the commands. For the decisions behind a migration, read the
[migration guide](/migration/). For projects to run, see the [demos](/examples/).

<div class="cards cards-2">
<a class="card card-link" href="/docs/quickstart/"><h3>Add RN2KMP to your app</h3><p>Requirements, versions, and every command from a clean clone to a running app, with the first things to check when the build fails.</p></a>
<a class="card card-link" href="/docs/annotations/"><h3>Annotations and types</h3><p>What you can export, and how each Kotlin type appears in TypeScript.</p></a>
</div>

## Repositories

| Repository | Role |
| --- | --- |
| [`gradle-plugin`](https://github.com/rn2kmp/gradle-plugin) | The Gradle plugin you apply in your Kotlin Multiplatform module. It runs the compiler and sets up the module. |
| [`compiler`](https://github.com/rn2kmp/compiler) | The annotations, the KSP processor, and the TypeScript, Android and iOS backends. |
| [`demo`](https://github.com/rn2kmp/demo) | The minimal plugin setup with a Kotlin function and a Compose component. |
| [`demo-pokedex`](https://github.com/rn2kmp/demo-pokedex) | A migration example with switchable screens and Expo Router navigation. |

Most projects only use the plugin. The compiler is used through it.

## The reference READMEs

The READMEs of the repositories are the reference for every setting and task, and they are versioned with the code:

- [Gradle plugin README](https://github.com/rn2kmp/gradle-plugin#readme): setup, settings, tasks, and where the
  generated package must live.
- [Compiler README](https://github.com/rn2kmp/compiler#readme): how the compiler works, what gets generated, the
  type mapping and the limitations.
