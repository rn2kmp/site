---
title: Supported types
nav: Supported types
description: Kotlin-to-TypeScript mappings, object lifetimes and current compiler limitations.
order: 5
---

## How Kotlin maps to JavaScript

| Kotlin | JavaScript |
| --- | --- |
| `Boolean`, `String`, `Char` | `boolean`, `string` |
| `Int`, `Double`, `Float`, `Long`, unsigned numbers… | `number` (`Long` and unsigned values lose precision above 2^53) |
| `T?` | `T \| null` |
| `List`, `Set`, `Array`, varargs | arrays |
| `Map<String, V>` | `Record<string, V>` |
| `@ReactNativeType` class (data class by default) | a plain object, copied across the bridge |
| `@ReactNativeType` enum | a union of the entry names |
| `@ReactNativeClass` class or interface | a JS class holding a handle to the Kotlin object; call `release()` when done |
| `@ReactNativeClass` object | a constant with its members |
| `suspend fun` | a function returning a `Promise` |
| Lambda parameter | a JS callback, called through a TurboModule event |
| `@ReactNativeComponent` composable | a React component: props from parameters, events from `() -> Unit` style callbacks |

Kotlin objects referenced from JavaScript stay alive in a handle registry until the JavaScript side releases them.

## StateFlow payloads and parameters

A `StateFlow<T>` export generates a hook returning `T | undefined` using the mapped TypeScript type of `T`.
For example, a `StateFlow<String?>` hook returns `string | null | undefined`. Kotlin `null` is a delivered value.
`undefined` means the current subscription is waiting for its initial value.

Use values the bridge can copy, such as primitives, enums, supported data classes and collections of supported
values. Exported object handles can own a flow, while the flow’s payload is passed by value. Functions can take
supported primitive arguments, including multiple arguments. The compiler rejects boxed `Char` payloads and
nullable `Char` arguments on this bridge. The 0.2.0 API covers read-only `StateFlow` observation. Other flow
types, including plain `Flow` and `SharedFlow`, are outside that API.

See [StateFlow exports](/docs/annotations/#stateflow) and the [ViewModel lifecycle example](/migration/state-management/).

## Limitations

- Generic declarations, recursive value types and function types outside parameters are rejected.
- Kotlin default parameter values must be passed from JavaScript, except for `Modifier` and the slots of components.
- Callback parameters on ordinary function exports stay registered. Generated StateFlow hooks have their own subscription cleanup.
- iOS rejects `Char` in nullable, collection or lambda positions, value classes, extension properties and unsigned
  varargs, which Kotlin/Native exports as opaque types.
- Two exported classes with the same name in different packages get the same Objective-C name.
- An uncaught Kotlin exception in a synchronous iOS call crashes the app. Suspend functions reject their promise.

<div class="callout">
<strong>Check the repository for changes</strong>
The project is young. The compiler README is the source of truth for the supported types, and these limitations may
have moved since this page was written.
</div>

See [Annotations](/docs/annotations/) for what you can export.
