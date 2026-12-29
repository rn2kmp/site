---
title: Use RN2KMP on the web
nav: Web
description: Generate one npm package for iOS, Android, React Native Web and React DOM with RN2KMP and Kotlin/JS.
order: 4
---

RN2KMP 0.3.0 adds a web entry to the generated npm package when the Kotlin module has a Kotlin/JS browser target. You can import the same Kotlin functions and Compose components from an Expo app using React Native Web or from a React DOM app. In an Expo project that targets mobile and web, the same package and import serve all three platforms.

## Configure the Kotlin browser target

Follow the [plugin installation](/docs/installation/) and add the browser target to your existing KMP module:

```kotlin
kotlin {
    js {
        browser()
    }
}
```

Keep your existing Android and iOS targets if the app also ships on mobile. Put shared exports in `commonMain`. Kotlin and library code used by those exports must compile for Kotlin/JS.

For Compose components, apply both `org.jetbrains.kotlin.plugin.compose` and `org.jetbrains.compose`. The latter makes the Skiko rendering assets available to the build. Use a Compose UI version with the embedded JS viewport API. The [installation demo’s version catalog](https://github.com/rn2kmp/demo/blob/main/kotlin-multiplatform-app/gradle/libs.versions.toml) uses Compose UI 1.13.0 for the browser target.

## Generate and install the package

Set [`packageDirectory`](/docs/configuration/#generated-package) to a folder inside the app that will install it. For the [standard project layout](/docs/getting-started/#project-layout), that folder is `react-native/packages/react-native-kmp`. In a standalone React DOM app, set it to `packages/react-native-kmp` inside that app instead.

Run the same Gradle task as for mobile from the Kotlin project root:

```bash
./gradlew :shared:generateReactNativeBindings
```

Then, from the app directory:

```bash
npm install ./packages/react-native-kmp
```

Gradle generates the Kotlin/JS output and includes the browser entry and rendering assets in the package. The app uses its usual web build commands.

## Expo and React Native Web

In an Expo app with [web support configured](https://docs.expo.dev/workflow/web/), use the same import from your existing route on Android, iOS and web. For the exports in [Getting started](/docs/getting-started/#first-build):

```tsx
import { Text, View } from 'react-native';
import { GreetingView, sayHello } from 'react-native-kmp';

export default function Screen() {
  return (
    <View>
      <Text>{sayHello('Expo')}</Text>
      <GreetingView
        greeting="Hello"
        style={{ width: 320, height: 160 }}
        onTap={() => console.log('tap')}
      />
    </View>
  );
}
```

```bash
npx expo start --web
npx expo export --platform web
```

Expo Router supports `single`, `static` and `server` as [web output modes](https://docs.expo.dev/versions/latest/config/app/#output). When a route is rendered on the server, Kotlin functions that do not access browser APIs can run there. The Compose component mounts in the browser.

## React DOM

Use the same exports in a React DOM project. This example uses a CSS-sized host for Compose:

```tsx
import { GreetingView, sayHello } from 'react-native-kmp';

export default function App() {
  return (
    <main>
      <h1>{sayHello('React DOM')}</h1>
      <GreetingView
        greeting="Hello"
        style={{ width: 320, height: 160 }}
        onTap={() => console.log('tap')}
      />
    </main>
  );
}
```

Start or build the app with its usual commands, such as `npm run dev` and `npm run build` in Vite. Give the Compose host a definite size through its style or parent layout.

RN2KMP 0.3.0 uses Kotlin/JS for the Kotlin module. If the generated package contains a `.wasm` file, it is a Skiko rendering asset. Kotlin/Wasm modules are outside the scope of this release.

If an Expo build fails during route export, see [Expo Router troubleshooting](/docs/troubleshooting/#expo-native-build-fails-while-exporting-server-routes).
