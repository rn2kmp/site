---
title: Migrate from i18next to Compose Multiplatform Resources
nav: Localization
description: Port React Native translations to Compose resources and declare supported app languages on Android, iOS and Expo.
order: 6
---

An i18next or react-i18next setup can translate an entire React Native screen at runtime. Android and iOS get the
list of supported languages from the installed app's native configuration. Check that list separately from the
JavaScript translation catalog. As an existing route moves to Compose, migrate its resources and make sure both
versions of the route follow the same language preference.

## Move one screen's strings to Compose resources

Start with the keys the screen uses. For example, move `t("items_title")` to a generated Compose resource.
In the Kotlin module, create these files under `src/commonMain/composeResources/`:

| File | Purpose |
| --- | --- |
| `values/strings.xml` | Complete default catalog for the migrated UI. This example uses English. |
| `values-fr/strings.xml` | French translations with the same resource keys. |

`values/strings.xml`:

```xml
<resources>
    <string name="items_title">Your items</string>
</resources>
```

`values-fr/strings.xml`:

```xml
<resources>
    <string name="items_title">Vos articles</string>
</resources>
```

In the composable:

```kotlin
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import your.app.generated.resources.Res
import your.app.generated.resources.items_title

@Composable
fun ItemsTitle() {
    Text(stringResource(Res.string.items_title))
}
```

Replace `your.app.generated.resources` with the generated resource package from your Kotlin module.
Use formatted resources and plurals where the original catalog uses interpolation or a count. Keep stable keys for
bundled content, such as a product category label or help text, and move those translations too. Check key coverage
and placeholder types against the default catalog. Default resources keep the screen usable when a translation is
missing, which can hide gaps during testing. [Compose localization](https://kotlinlang.org/docs/multiplatform/compose-localize-strings.html)

## Declare the languages in the installed app

During migration, the app that users install is the React Native host. Set the supported languages on that app.
When the Compose app takes over, carry the same declarations to its Android application and iOS target.
Inspect the project's existing configuration first and reuse its source of truth.

### Android application

For a manually managed list, put this example in the application's `src/main/res/xml/locales_config.xml`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<locale-config xmlns:android="http://schemas.android.com/apk/res/android">
    <locale android:name="en" />
    <locale android:name="fr" />
</locale-config>
```

Set `android:localeConfig="@xml/locales_config"` on the existing `<application>` element in the host's
`AndroidManifest.xml`. Include the default language. This is the list Android 13 and later uses for its per-app
language picker. If the project already uses AGP's `generateLocaleConfig`, keep a single mechanism and inspect
the merged manifest and generated locale list. Confirm that the list includes languages whose UI strings live in
Compose resources. [Android per-app language preferences](https://developer.android.com/guide/topics/resources/app-languages)

### iOS application and Xcode

In Xcode, open the app project and add the languages under **Project → Info → Localizations**. In a checked-in
Xcode project, the corresponding list is `knownRegions` in `project.pbxproj`. Preserve existing entries such as
`Base`. When the translations are managed by Compose resources, declare them in the **app target's**
`Info.plist` using `CFBundleLocalizations`. Add this key and array inside the app's existing plist dictionary:

```xml
<key>CFBundleLocalizations</key>
<array>
    <string>en</string>
    <string>fr</string>
</array>
```

Keep the development language aligned with the actual fallback. Localize native strings separately when needed,
including the app display name and permission prompts. Verify the supported locales in the built app bundle.
[Xcode localizations](https://developer.apple.com/documentation/xcode/adding-support-for-languages-and-regions)
· [Apple bundle keys](https://developer.apple.com/library/archive/documentation/General/Reference/InfoPlistKeyReference/Articles/CoreFoundationKeys.html)

### Expo projects with generated native files

If Expo Prebuild generates the native host, put the locale declaration in the app config. Merge the following
entry into the existing `expo.plugins` list, using the version of `expo-localization` compatible with your SDK
(`npx expo install expo-localization` if needed):

```json
{
  "expo": {
    "plugins": [
      ["expo-localization", { "supportedLocales": ["en", "fr"] }]
    ]
  }
}
```

Rebuild the development or release app and inspect the generated Android and iOS configuration. For projects that
maintain their native files directly, update those projects through their normal workflow.
[Expo localization](https://docs.expo.dev/guides/localization/#enabling-per-app-language-selection-via-system-settings)

## Keep the React Native and Compose screens in the same language

- Keep the React Native catalogs for every route that still uses them. Retain the old screen's keys while it
  remains available for rollback.
- Check where the app's language choice is stored. If an in-app picker only changes the JavaScript locale,
  preserve that preference. Either connect both runtimes to a shared locale choice or pass host-resolved strings
  as props until both paths can follow the same locale source.
- Rebuild and install on Android and iOS. Switch to a secondary language in the device's per-app language
  settings where available. On both platforms, test the default language, relaunch the app, and open the same
  route in React Native and Compose. If the app already offers its own picker, repeat the check using that picker.
- Verify placeholders, plurals, bundled content, and layout with longer translations. Check that every language
  advertised to the OS is covered across both the migrated and the remaining screens.
