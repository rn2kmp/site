---
title: Documentation
nav: Overview
description: The commands, settings and reference for the rn2kmp Gradle plugin and compiler.
order: 1
---

The documentation covers the commands. For the decisions behind a migration, read the
[migration guide](/migration/). For projects to run, see the [demos](/examples/).

<div class="cards cards-2">
<a class="card card-link" href="/docs/getting-started/"><h3>Getting started</h3><p>Set up the two projects and run your first exports.</p></a>
<a class="card card-link" href="/docs/installation/"><h3>Installation</h3><p>Apply the Gradle plugin and install the generated package.</p></a>
<a class="card card-link" href="/docs/web/"><h3>Web</h3><p>Use the generated package with Expo, React Native Web and React DOM.</p></a>
<a class="card card-link" href="/docs/annotations/"><h3>Annotations</h3><p>Export functions, types and Compose components.</p></a>
<a class="card card-link" href="/docs/supported-types/"><h3>Supported types</h3><p>Look up Kotlin-to-TypeScript mappings and compiler limits.</p></a>
<a class="card card-link" href="/docs/configuration/"><h3>Configuration</h3><p>Set package coordinates and the Expo Android Kotlin version.</p></a>
<a class="card card-link" href="/docs/troubleshooting/"><h3>Troubleshooting</h3><p>Fix common installation and build problems.</p></a>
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
