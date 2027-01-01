package dev.rn2kmp.website.data

/**
 * Everything that identifies the project and is shared by the layout, the sitemap and the pages.
 */
object Site {
    const val NAME = "RN2KMP"
    const val TAGLINE = "Migrate your React Native app to Kotlin Multiplatform, one screen at a time."
    const val DESCRIPTION =
        "RN2KMP generates the bridge between Kotlin Multiplatform and React Native, so you can move an app " +
                "to Compose Multiplatform one screen at a time, without a rewrite."
    const val BASE_URL = "https://rn2kmp.dev"
    const val GITHUB_ORG = "https://github.com/rn2kmp"

    /**
     * The main navigation. The path doubles as the prefix that marks the current section.
     */
    val nav
        get() = listOfNotNull(
            NavItem("Migration", "/migration/"),
            NavItem("Docs", "/docs/"),
            NavItem("Ecosystem", "/ecosystem/"),
            NavItem("Examples", "/examples/"),
            NavItem("Skills", "/skills/"),
            // Shown once there is something to read.
            NavItem("Blog", "/blog/").takeIf { articles.isNotEmpty() },
        )

    val footerNav
        get() = nav + listOf(
            NavItem("Benchmarks", "/benchmarks/"),
            NavItem("Case studies", "/case-studies/"),
            NavItem("Changelog", "/changelog/"),
        )

    /**
     * The articles, published on Medium. Add them here, newest first:
     * `Article(title, description, "yyyy-MM-dd", "Author name", url)`.
     */
    val articles = listOf(
        Article(
            title = "It took us three days to upgrade Expo by one SDK version",
            description = "What it took to move ControlResell from Expo SDK 53 to 54, from preparing device tests " +
                "to rebuilding React Native from source on iOS.",
            date = "2027-01-01",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/it-took-us-three-days-to-upgrade-expo-by-one-sdk-version-7d39b2d7ed22",
        ),
        Article(
            title = "Is React Native still a good choice in 2027?",
            description = "Why AI-assisted development changes the trade-off between React Native's familiar " +
                "tooling and the cost of maintaining its runtime, native integrations, and dependencies.",
            date = "2026-12-31",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/is-react-native-still-a-good-choice-in-2027-953ffd3f2456",
        ),
        Article(
            title = "RN2KMP 0.3.0 brings Kotlin and Compose to React Native Web and React DOM",
            description = "How RN2KMP generates one npm package for iOS, Android, React Native Web, and React DOM, " +
                "with the same imports for Kotlin functions and Compose components.",
            date = "2026-12-30",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/rn2kmp-0-3-0-brings-kotlin-and-compose-to-react-native-web-and-react-dom-b1b91140e0c5",
        ),
        Article(
            title = "What a 14× faster home screen teaches us about migrating from React Native to KMP",
            description = "What a warehouse app rewrite revealed about startup performance, and how to " +
                "measure and migrate one slow screen with RN2KMP.",
            date = "2026-12-27",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/what-a-14-faster-home-screen-teaches-us-about-migrating-from-react-native-to-kmp-783858a6194d",
        ),
        Article(
            title = "Why AI didn’t kill multiplatform frameworks",
            description = "How AI changes the cost of building native apps and why shared Kotlin logic " +
                "still helps keep behavior consistent across platforms.",
            date = "2026-12-20",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/why-ai-didnt-kill-multiplatform-frameworks-c6ba7e557fa9",
        ),
        Article(
            title = "Our React Native app ran out of Sentry quota. Then we looked at the crashes.",
            description = "What a Sentry quota warning and an investigation into mobile crashes taught us " +
                "about the cost of maintaining native dependencies in a React Native app.",
            date = "2026-12-16",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/our-react-native-app-ran-out-of-sentry-quota-then-we-looked-at-the-crashes-c478f1807730",
        ),
        Article(
            title = "Why might new mobile frameworks solve only half of React Native’s problems?",
            description = "What NitroUI and Exact address, what teams still have to maintain, and how to " +
                "ship a first Compose screen in an existing React Native app.",
            date = "2026-12-02",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/why-might-new-mobile-frameworks-solve-only-half-of-react-natives-problems-d292378cd8c8",
        ),
        Article(
            title = "Who owns navigation during a React Native to Kotlin Multiplatform migration?",
            description = "The Pokédex shows how to switch a detail screen from React Native to Compose and back " +
                "while Expo Router keeps the same route and back stack.",
            date = "2026-12-01",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/who-owns-navigation-during-a-react-native-to-kotlin-multiplatform-migration-d74297e3aec6",
        ),
        Article(
            title = "What a backend proxy taught us about migrating from React Native to Kotlin Multiplatform",
            description = "How ControlResell moved its API from Express to Ktor in stages and used the same idea " +
                "to integrate Compose screens into React Native.",
            date = "2026-11-30",
            author = "Nathan Fallet",
            url = "https://nathanfallet.medium.com/what-a-backend-proxy-taught-us-about-migrating-from-react-native-to-kotlin-multiplatform-c21daf129b9f",
        ),
        Article(
            title = "Why We Don’t Need Libraries in Kotlin Multiplatform",
            description = "A battery-level example shows how expect/actual lets Kotlin Multiplatform call Android and iOS APIs " +
                "without adding a third-party library for a simple system call.",
            date = "2025-11-06",
            author = "Nathan Fallet",
            url = "https://medium.com/@nathan.fallet/why-we-dont-need-libraries-in-kotlin-multiplatform-298053c79a77",
        ),
    )

    /**
     * Where each part of the project lives, in the order of the footer.
     */
    val repositories = listOf(
        Repository("Installation demo", "$GITHUB_ORG/demo", "A Kotlin function and a Compose component in Expo."),
        Repository("Pokédex demo", "$GITHUB_ORG/demo-pokedex", "Switch screens incrementally while Expo Router keeps navigation."),
        Repository("Gradle plugin", "$GITHUB_ORG/gradle-plugin", "Runs the compiler in your KMP project."),
        Repository("Compiler", "$GITHUB_ORG/compiler", "Annotations, KSP processor and the three backends."),
        Repository("Agent Skills", "$GITHUB_ORG/skills", "Migration workflows for coding agents."),
        Repository("This website", "$GITHUB_ORG/site", "Ktor and Freemarker, shipped as a Docker image."),
    )
}

data class Article(val title: String, val description: String, val date: String, val author: String, val url: String)

data class NavItem(val label: String, val path: String)

data class Repository(val name: String, val url: String, val description: String)
