---
title: React Native VisionCamera Alternative for Kotlin Multiplatform
nav: VisionCamera to KMP
description: Move a React Native VisionCamera screen to KMP Vision Camera and check permissions, capture, orientation and frame processing on iOS and Android.
order: 5
---

[KMP Vision Camera](https://github.com/nathanfallet/kmp-vision-camera) is an independent Kotlin Multiplatform port of
React Native VisionCamera V5. It targets Android and iOS, with a Kotlin camera engine and optional Compose UI. The
project is in early development. Check the release and the capabilities of the devices your app supports before
replacing a production camera flow.

## Map the camera features you use

| If your screen uses | Start with | What to verify |
| --- | --- | --- |
| Camera preview and a front or back device | The Compose `Camera` and device selection helpers | Permission denial, switching lenses and resuming after backgrounding. |
| Photo or video capture | The corresponding camera output | Orientation, mirroring, output format, audio permission if you record sound, and what the next screen receives. |
| Frame processing or barcode scanning | A frame output or the barcode module | Which processors need new Kotlin code, frame formats, throughput and scan results on both platforms. |

See the [KMP Vision Camera docs](https://visioncamera.nathanfallet.me/) for dependencies, platform permissions and
working API examples.

## Migrate one capture flow

1. Write down what the current route receives and what it returns after capture or cancellation. Keep the existing
   React Native route and camera available while the Compose version is under test.
2. Start with preview, permission handling and one photo on a physical Android device and iPhone. Check the
   resulting image in the existing downstream flow before moving extra outputs or add-ons.
3. Host the new Compose screen in the same route through RN2KMP. Pass any result through a supported component
   event, and keep the React Native route responsible for how the app opens and closes the camera.
4. Test permission denial, returning from settings, rotation and backgrounding. Confirm the previous screen
   receives the same result and that the camera releases when the route closes.

See [Navigation and Fabric](/migration/navigation/) for the host route and event pattern, and
[the migration guide](/migration/#plan-the-way-back) for switching back to the original screen.

[See all library alternatives](/migration/libraries/)
