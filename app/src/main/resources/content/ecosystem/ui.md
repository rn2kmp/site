---
title: Adaptive UI for Compose Multiplatform with Calf
nav: Adaptive UI
description: Find Compose Multiplatform alternatives for React Native switches, buttons, sheets and navigation bars with Calf on Android and iOS.
order: 7
---

When you move a React Native screen to Compose Multiplatform, you can keep your app’s own design and use platform-adaptive controls where they fit. **Calf** (Compose Adaptive Look & Feel) provides shared Compose APIs for controls such as switches, alerts, date pickers and tab bars. On iOS, some controls embed UIKit and others reproduce Cupertino or Liquid Glass styling in Compose. On Android, the controls generally use Material components. [Calf UI documentation](https://mohamedrejeb.github.io/Calf/ui/)

## Find an equivalent control

Start with the behavior you use in React Native. Match it against the Calf API for each platform, including how it opens, dismisses and reports a change.

| What the React Native screen uses | Calf option | What to check on Android and iOS |
| --- | --- | --- |
| Switch or toggle | [`AdaptiveSwitch`](https://mohamedrejeb.github.io/Calf/ui/adaptive-switch/) | Material on Android and a Compose-rendered Cupertino or Liquid Glass look on iOS. Check checked, unchecked and disabled states. |
| Buttons and icon actions | [`AdaptiveButton`](https://mohamedrejeb.github.io/Calf/ui/adaptive-button/), [`AdaptiveIconButton`](https://mohamedrejeb.github.io/Calf/ui/adaptive-icon-button/) | Material on Android, Cupertino or Liquid Glass styling on iOS. Check icon labels and touch targets. |
| Press feedback and sliders | [`adaptiveClickable`](https://mohamedrejeb.github.io/Calf/ui/adaptive-clickable/), [`AdaptiveSlider`](https://mohamedrejeb.github.io/Calf/ui/adaptive-slider/) | Compare ripple versus scaling feedback, and check slider steps, value changes and accessibility. |
| Alerts and action sheets | [`AdaptiveAlertDialog` and `AdaptiveBasicAlertDialog`](https://mohamedrejeb.github.io/Calf/ui/adaptive-alert-dialog/) | Material dialogs on Android and native `UIAlertController` on iOS. Check cancel and destructive actions, plus what content the platform can display. |
| Bottom sheets and dropdown menus | [`AdaptiveBottomSheet`](https://mohamedrejeb.github.io/Calf/ui/adaptive-bottom-sheet/), [`AdaptiveDropDown`](https://mohamedrejeb.github.io/Calf/ui/adaptive-drop-down/) | Compare sheet presentation and dismissal. The dropdown uses Material on Android and a native pull-down menu on iOS. |
| Dates, date ranges and time | [Adaptive date pickers](https://mohamedrejeb.github.io/Calf/ui/adaptive-date-picker/), [`AdaptiveTimePicker`](https://mohamedrejeb.github.io/Calf/ui/adaptive-time-picker/) | Calf offers inline, compact and range date selection. Check supported iOS versions, date bounds, locale and selection behavior. |
| Progress indicator | [`AdaptiveCircularProgressIndicator`](https://mohamedrejeb.github.io/Calf/ui/adaptive-circular-progress-indicator/) | Compare the Material indicator with the iOS-style rendering and check how loading is announced. |
| Tabs, top bars and toolbars | [`AdaptiveNavigationBar`](https://mohamedrejeb.github.io/Calf/ui/adaptive-navigation-bar/), [`AdaptiveTopBar`](https://mohamedrejeb.github.io/Calf/ui/adaptive-top-bar/), [`AdaptiveToolbar`](https://mohamedrejeb.github.io/Calf/ui/adaptive-toolbar/) | Tabs use Material 3 on Android and native `UITabBar` on iOS, including the system appearance on iOS 26. The top bar uses `UINavigationBar` on iOS. The toolbar uses native `UIToolbar` for Liquid Glass on iOS 26+ and Material elsewhere. Check opt-ins and customization limits. |

During an incremental migration, React Native can keep the global routes, back stack and tab bar. Try Calf on a control the migrated screen owns, such as a settings switch or an alert. Evaluate the adaptive tab bar when Compose owns that part of the interface. [Navigation during migration](/migration/navigation/)

## Try it on one screen

1. Check the [Calf installation and compatibility guide](https://mohamedrejeb.github.io/Calf/ui/) for your Kotlin and Compose versions, Android SDK requirements and experimental APIs. Use the `calf-ui` artifact for the controls on this page.
2. Follow Calf’s framework-export instructions for iOS using the framework that your host actually loads. Rebuild the native app and exercise the control inside its real route.
3. Keep the application state in its existing owner. For example, pass the current value and an update callback to the switch.

```kotlin
import androidx.compose.runtime.Composable
import com.mohamedrejeb.calf.ui.toggle.AdaptiveSwitch

@Composable
fun NotificationsSwitch(enabled: Boolean, onEnabledChange: (Boolean) -> Unit) {
    AdaptiveSwitch(checked = enabled, onCheckedChange = onEnabledChange)
}
```

Compare both versions with matching data, locale and device settings. If the screen has a custom design, compare the adaptive control with the original on both platforms before choosing it. Check long labels, accessibility, focus and interactions such as dismissing a sheet or changing tabs.

[Calf repository](https://github.com/MohamedRejeb/Calf) · [Release notes](https://github.com/MohamedRejeb/Calf/releases)
