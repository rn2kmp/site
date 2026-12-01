---
title: React Native to Kotlin Multiplatform Migration Guide
nav: The approach
description: How to start moving a React Native app to Kotlin Multiplatform without pausing your releases.
order: 1
---

You do not need a rewrite. RN2KMP lets a React Native app render **Compose Multiplatform screens** and call **Kotlin
Multiplatform code**, so the app keeps shipping while screens move over one at a time. This guide is about the
decisions. The commands are in the [quickstart](/docs/quickstart/), and a working project is the
[Pokédex demo](/examples/#migration-demo).

<div class="callout">
<strong>The rule of thumb</strong>
React Native keeps the app together until the last screen is gone. Every step below is a slice you can ship, and
revert, on its own.
</div>

## The path in six steps

1. **Choose the first screen.** Start small and visible: a screen with few ways in and out, that owns its data, and
   where shared Kotlin logic pays off. See [how to choose](#choose-the-first-screen).
2. **List the behaviours to preserve.** Write down what the current screen does before you touch it. This list is
   your acceptance test. See [the inventory](#list-the-behaviours-to-preserve).
3. **Keep React Native navigation.** The router stays in React Native. The Compose screen is hosted inside a route,
   and tells the router what happened with events. The [navigation page](/migration/navigation/) explains who
   controls what.
4. **Ship the slice.** Generate the package, render the Compose component in the existing route, and release it like
   any other change.
5. **Plan the way back.** Keep the React Native screen until the Compose one has proven itself, and choose between
   them without changing the route. See [rollback](#plan-the-way-back).
6. **Retire the shell.** When the last screen is on Kotlin Multiplatform, remove React Native. See
   [when to stop](#decide-when-to-retire-the-shell).

## Choose the first screen

A good first screen has most of these traits:

- **Few exits.** It is opened from one or two places and leaves through one or two. Each exit is an event to wire.
- **Its own data.** It does not depend on a deep tree of React context or on state shared with neighbouring screens.
- **A lot of logic you would like to share.** Validation, formatting, parsing or rules that you also need on a
  server or on another platform are the best candidates: that code can move to `commonMain` without a UI.
- **Visible, but not critical.** Pick something users notice but where a bug does not stop a purchase or a login.
- **Few native dependencies.** A screen built around a native module you have not ported yet is a poor start.
  Before choosing the screen, check [library alternatives](/migration/libraries/) for the dependencies it uses.

Avoid starting with the root navigator, an authentication flow or a screen that every other screen reads from. They
touch everything, so they are cheaper once the leaves are done.

> The smallest useful slice is not always a whole screen. A single function can move first: a `@ReactNativeFunction`
> that your TypeScript calls looks like any other function, and it proves the toolchain in your app before a UI is
> involved.

## List the behaviours to preserve

Before the first line of Kotlin, write what the screen does today. Use the list as a review checklist for the new
version, and for QA.

| Area | Questions to answer |
| --- | --- |
| **Inputs** | Which props, route params and query strings does it read? Which are optional? |
| **Outputs** | Which callbacks does it call, which routes does it open, what does it return to the previous screen? |
| **States** | Loading, empty, error, offline, partial data. What does each look like? |
| **Interactions** | Gestures, scrolling, keyboard handling, pull to refresh, haptics. |
| **System** | Back button, safe areas, status bar, orientation, dark mode, text scaling. |
| **Accessibility** | Labels, focus order, announcements, large text. |
| **Analytics** | Events and properties the product team relies on. |
| **Entry points** | Deep links, push notifications and universal links that open it. |

The inputs and outputs rows become the **props and events** of the Compose component, so they are worth getting
right: they are the contract between the React Native side and the Kotlin side.

## Keep React Native navigation

During the migration, the React Native router owns every route, the back stack, deep links and transitions. The
Compose screen is a child of a route. It receives its data as props, and reports what the user did through events.
The Kotlin code never navigates on its own.

This keeps both worlds working while the app is half migrated, and it means a migrated screen can be opened from
any React Native screen and can open any of them. Read [Navigation and Fabric](/migration/navigation/) for the
detail, including the trip from a React Native screen to a Compose screen and back.

## Ship the slice

1. Annotate the composable with `@ReactNativeComponent`, and its callbacks become events.
2. Run `./gradlew :shared:generateReactNativeBindings` and install the generated package. This is described in the
   [quickstart](/docs/quickstart/).
3. Render the generated component from the route that used to render the React Native screen.
4. Test on both platforms with the inventory above, then release.

Releasing a slice goes through your usual release process, with two differences. The new screen is **native code**, so
it ships in a **new app binary** (a store release), not in an over-the-air JavaScript update. And the build now
compiles Kotlin: the Android build publishes the Kotlin module for you, and the iOS build compiles the Kotlin
framework through the module's podspec, so your CI needs the Kotlin toolchain next to the React Native one.

## Plan the way back

A migration you can undo is a migration you can ship on a Friday. Keep the old screen next to the new one for as long
as the new one is unproven, and let the **route** stay the same:

```tsx
import { useFlag } from '../flags'; // your own feature flag layer
import { ProfileScreen } from '../screens/ProfileScreen'; // the React Native version
import { ProfileView } from 'react-native-kmp'; // the generated Compose component

export default function Profile() {
  const useCompose = useFlag('profile-compose');
  return useCompose ? <ProfileView style={{ flex: 1 }} /> : <ProfileScreen />;
}
```

The URL, the deep links and the analytics screen name do not change when the flag flips. Rolling back is then a
configuration change, **if these conditions hold**:

- **Both versions are in the binary.** The flag can only switch between screens that are already shipped. The release
  that introduces the Compose screen cannot be rolled back by a flag alone: it needs the flag to default to the
  React Native screen, or a new release.
- **The flag can be changed without a release**, for example from a remote configuration service, and it reaches
  users who are offline or on an old cached value. Decide what the default is when the flag cannot be read.
- **Both versions read and write the same data.** If the Compose screen saves something the React Native one does not
  understand, flipping back loses it or breaks it.

The flag layer here is whatever you already use: RN2KMP does not provide one.

Delete the React Native version once the Compose one has been on for a full release cycle without a regression. From
then on, rolling back means releasing a new binary again.

## Decide when to retire the shell

React Native is the shell around your migrated screens: the router, the root component and the native projects it
generates. You can retire it when:

- every route renders a Compose screen, and no flag still points to a React Native one;
- the remaining TypeScript only wires routes, and a Kotlin navigation library can take it over;
- deep links, push handling and the app lifecycle are covered by the Kotlin app.

At that point the Kotlin Multiplatform app already exists as a project of its own, because that is where your
screens lived all along. Before you remove the React Native app and ship the Kotlin Multiplatform app, plan what
the switch does to installed apps:

- **The update path.** The new app replaces the old one under the same bundle identifier and signing key, so it
  must keep the data and the sign-in session the old one stored (secure storage, databases, preferences), or migrate
  them on first launch.
- **Local data and the session.** React Native storage libraries do not share a format with their Kotlin
  equivalents. Read the old storage once, move it, and test an update from the oldest version you still support.
- **Services still on the React Native side.** Push registration, analytics, crash reporting and any JavaScript-only
  SDK need a Kotlin replacement before the shell goes.

Test the update from a real previous release, not only a fresh install.

## Where to go next

Working with Claude Code or Codex? [Install the migration skill](/skills/) to plan or move one screen with your agent.

<div class="cards cards-3">
<a class="card card-link" href="/migration/navigation/"><h3>Navigation and Fabric</h3><p>Who controls what when React Native and Compose live together.</p></a>
<a class="card card-link" href="/docs/quickstart/"><h3>Add RN2KMP to your app</h3><p>Connect your own Kotlin module and React Native app.</p></a>
<a class="card card-link" href="/examples/#migration-demo"><h3>Run the Pokédex</h3><p>Switch the list and detail screens independently while React Native keeps navigation.</p></a>
</div>
