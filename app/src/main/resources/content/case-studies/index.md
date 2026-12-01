---
title: Migration case studies
nav: Case studies
description: Read how ControlResell moved from Express to Ktor and applied the same staged approach to React Native and Kotlin Multiplatform.
order: 1
---

## ControlResell

ControlResell kept Express in front of its backend while moving routes to Ktor. Express forwarded requests for migrated routes, and the team later served Ktor directly. On mobile, the team tried the same principle at the screen level: keep the React Native shell and render Compose inside individual routes. The manual Android and iOS integration motivated RN2KMP.

The account describes a completed backend migration and the mobile integration work that led to the tool. [Read the ControlResell case study on DEV](https://dev.to/nathanfallet/what-a-backend-proxy-taught-us-about-migrating-from-react-native-to-kotlin-multiplatform-3aid) · [Read the Medium edition](https://nathanfallet.medium.com/what-a-backend-proxy-taught-us-about-migrating-from-react-native-to-kotlin-multiplatform-c21daf129b9f)
