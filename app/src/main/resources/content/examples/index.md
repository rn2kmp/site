---
title: Run the demo
nav: Run the demo
description: Clone a ready-made React Native app that renders a Compose Multiplatform component, and run it.
---

One demo, kept small on purpose. Run it to see RN2KMP work before touching your own project. When you are ready to
connect your own app, follow [Add RN2KMP to your app](/docs/quickstart/): it repeats the steps this demo went through.

<div class="demo-card card">
<div><h3>The source</h3><p>Everything on this page lives in one repository.</p><a class="chip" href="https://github.com/rn2kmp/demo">github.com/rn2kmp/demo</a></div>
</div>

## What is in it

| Folder | What it is |
| --- | --- |
| `react-native-app` | An Expo app, created with `create-expo-app`, reset to the default and prebuilt to have its own native projects. |
| `kotlin-multiplatform-app` | A Kotlin Multiplatform app created from the IntelliJ IDEA or Android Studio template, with the rn2kmp plugin applied to its `shared` module. |

The `shared` module exports a `sayHello` function and an `App` composable. The Expo app imports both from the
generated package:

```tsx
import { StyleSheet } from "react-native";
import { App, sayHello } from "react-native-shared";

export default function Index() {
  console.log(sayHello("World")); // Call a function from KMP

  return (
    <App style={styles.container}/> // Render a component from KMP
  );
}

const styles = StyleSheet.create({
  container: { flex: 1, alignItems: "center", justifyContent: "center" },
});
```

## What it proves

- A **Kotlin function** is called from TypeScript like any other function.
- A **Compose Multiplatform screen** renders inside a React Native route, and takes React Native layout props such
  as `style`.
- The generated package is **installed like any npm package**, and the Android and iOS builds compile the Kotlin
  code for you.

It does not yet show a list and detail flow between React Native and Compose, or a rollback between the two
versions of a screen. Those are described in the [navigation page](/migration/navigation/) as a pattern, and will get
their own example.

## Run it

Pinned to the revision the versions below belong to:

```bash
git clone https://github.com/rn2kmp/demo
cd demo
git checkout 805550d
cd kotlin-multiplatform-app
./gradlew generateReactNativeBindings

cd ../react-native-app
npm install ./packages/kotlin-multiplatform-app
npm run ios       # or: npm run android
```

**Expected result:** the app starts, logs `Hello, World!` from the Kotlin function, and shows the Compose screen
inside the React Native view.

### What it was built with

Revision [`805550d`](https://github.com/rn2kmp/demo/tree/805550d13205dfeddc77c4c8a4b7f242c2022c12) of the demo.

| Tool | Version |
| --- | --- |
| rn2kmp Gradle plugin | `0.1.0` |
| React Native / Expo SDK / React | `0.88.1` / `~58.1.0` / `19.3.0` |
| Kotlin / Compose Multiplatform | `2.4.21` / `1.12.2` |
| Android Gradle Plugin / Gradle | `9.1.1` / `9.5.1` |

You need the usual native toolchains: a JDK for Gradle and the Android SDK for `npm run android`, Xcode and CocoaPods
for `npm run ios` (macOS only). The demo does not pin a Node or JDK version.

The [requirements](/docs/quickstart/#requirements) and the list of build failures are on the other page. The demo's
[README](https://github.com/rn2kmp/demo#readme) explains how each step was created.

## Next

Connect your own app: [Add RN2KMP to your app](/docs/quickstart/). Or decide what to move first:
[pick your first screen](/migration/#choose-the-first-screen).
