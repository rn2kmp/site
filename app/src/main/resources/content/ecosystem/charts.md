---
title: Charts in Compose Multiplatform with KoalaPlot
nav: Charts
description: Move React Native charts to Compose Multiplatform with KoalaPlot on Android, iOS, desktop, and the web.
order: 8
---

[KoalaPlot](https://github.com/KoalaPlot/koalaplot-core) is an MIT-licensed charting library for Compose Multiplatform.
It supports line, area, bar, scatter, pie, donut, and radar charts. Plot elements are composables, so you can
customize axes, labels, legends, and styling to match the chart you are replacing.

## Add it to the shared module

Declare the dependency in `commonMain.dependencies` and choose a version whose Kotlin and Compose dependencies fit
your project. Check the [KoalaPlot releases](https://github.com/KoalaPlot/koalaplot-core/releases) when upgrading.

```kotlin
commonMain.dependencies {
    implementation("io.github.koalaplot:koalaplot-core:0.13.0")
}
```

This release publishes Android, iOS, desktop JVM, Kotlin/JS, and Kotlin/Wasm variants. With
[RN2KMP on the web](/docs/web/), the embedded Compose component uses the Kotlin/JS variant. Give the component a
definite size in the browser so the chart has space to render. For a first plot, use
[KoalaPlot’s getting started example](https://koalaplot.github.io/docs/getting-started/).

## Move one chart first

Start with one chart and keep its existing data source. Put the chart in a Compose component and map the existing
data to its series. If the React host still owns the data, pass it in through [supported props](/docs/supported-types/).
The existing route can keep its own loading, error, and navigation behaviour.

Compare both charts with identical data. Check axis ranges, date and number formatting, empty states, and any
interactions the original chart offers. Test touch on Android and iOS, and mouse or keyboard behaviour if the chart
also ships on the web. Keep an accessible text summary or data table available when the chart conveys information
the reader needs.
