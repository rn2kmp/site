---
title: Troubleshooting
nav: Troubleshooting
description: Diagnose plugin resolution, missing bindings, Expo builds and native setup on Android and iOS.
order: 7
---

| Symptom | What to check |
| --- | --- |
| `npm install` cannot find the package, or the `shared` package is missing | The package was not generated yet. Run `./gradlew :shared:generateReactNativeBindings` first: a fresh clone does not contain it. |
| `pod install` looks for a pod on the public CocoaPods trunk | The generated package is outside the React Native app. Set `packageDirectory` to a folder inside it. |
| Components do not accept `style`, or `react` types are missing | Same cause: TypeScript and Metro resolve imports from the real location of the files. Move the package inside the app. |
| The plugin cannot be resolved | Declare `mavenCentral()` in `pluginManagement` and `dependencyResolutionManagement`. For a local build of the plugin, add `mavenLocal()` too. |
| Gradle complains about the version or group | Set `group` and `version` on the Kotlin Multiplatform project. |
| The generated component cannot be loaded in Expo Go | Expo Go cannot load native code. Use a development build: `npx expo prebuild`, then `npm run ios` or `npm run android`. |
| A Kotlin version mismatch on Android | Set `kotlinVersion` in `expo-build-properties` to a version compatible with your Kotlin Multiplatform app. |
| The TypeScript API is out of date | The exported Kotlin API changed. Run the generation task again. |

## Expo native build fails while exporting server routes

If the Android or iOS build logs `Exporting server` and then
`Cannot read properties of undefined (reading 'getEnforcing')`, check the Expo Router
[web output mode](https://docs.expo.dev/versions/latest/config/app/#output). With `web.output: "server"`,
Expo SDK 58 can evaluate a route in Node while preparing the native build. A route that imports a
native module can fail there because the native TurboModule registry is unavailable.

Regenerate your bindings with the updated RN2KMP compiler so Expo's server export can
inspect a native-only package without loading its native module. Keep the output mode
your app needs.

On earlier versions, if your app uses neither API routes nor server rendering, set
`expo.web.output` to `"single"` in `app.json` or the equivalent app config, then rebuild.

```json
{
  "expo": {
    "web": {
      "output": "single"
    }
  }
}
```

If your web app needs server rendering or API routes, keep `"server"` for its web build.
Expo's `export:embed` accepts `--skip-server` for the native bundle step. Apply it only
to the native export in your build configuration.

If the **web server** itself responds with HTTP 500 and `window is not defined`, regenerate
the package with the updated RN2KMP compiler so Skiko's browser setup is skipped on
the server. The server can evaluate Kotlin/JS functions that do not need browser APIs.
The Compose host mounts in the browser after the page loads.

On earlier versions, loading RN2KMP with a dynamic import inside a React `useEffect`
also avoids the error. This fallback displays a placeholder in the server HTML.

## Expo finds the bridge pod but not the Kotlin pod

Check the generated bridge podspec for its Kotlin pod dependency. Verify that the matching local podspec exists and
check whether the generated Podfile and CocoaPods resolve it from the intended path. In the Bluesky fork, Expo found
the bridge through pnpm's local `link:` dependency, but CocoaPods needed an explicit local path for the Kotlin pod.

For this layout, the fork adds the following entry to the existing `ios.extraPods` array of `expo-build-properties`:

```js
{name: 'shared', path: '../kmp/shared'}
```

Use the pod name declared by your Kotlin podspec and the path from the generated Podfile. Generate the bindings and
the placeholder Kotlin framework before installing pods, then apply the Expo configuration through the app’s
existing iOS Prebuild workflow and rebuild. Verify the pod resolves locally and that the Compose route opens on iOS.
[Bluesky fork build notes](https://github.com/rn2kmp/demo-bluesky/blob/3d4c482445a9532b04c1227941a05920a256e7c5/docs/build.md#native-compose-screens) · [Expo BuildProperties](https://docs.expo.dev/versions/latest/sdk/build-properties/)

If the build still fails, open an issue on the [gradle-plugin](https://github.com/rn2kmp/gradle-plugin/issues)
repository with the failing command and its output.

For setup commands, see [Installation](/docs/installation/). For build settings, see [Configuration](/docs/configuration/).
