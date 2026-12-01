<#macro page layout>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, viewport-fit=cover">
    <meta name="color-scheme" content="dark">
    <meta name="theme-color" content="#0b0622">
    <title><#if layout.canonical?ends_with("rn2kmp.dev/")>${layout.title}<#else>${layout.title} — RN2KMP</#if></title>
    <meta name="description" content="${layout.description}">
    <link rel="canonical" href="${layout.canonical}">

    <meta property="og:type" content="website">
    <meta property="og:site_name" content="RN2KMP">
    <meta property="og:title" content="${layout.title}">
    <meta property="og:description" content="${layout.description}">
    <meta property="og:url" content="${layout.canonical}">
    <meta property="og:image" content="https://rn2kmp.dev/img/og.png">
    <meta name="twitter:card" content="summary_large_image">
    <meta name="twitter:title" content="${layout.title}">
    <meta name="twitter:description" content="${layout.description}">
    <meta name="twitter:image" content="https://rn2kmp.dev/img/og.png">

    <link rel="icon" type="image/png" href="/favicon.png">
    <link rel="stylesheet" href="/css/styles.css?v=${assets}">
    <#list layout.snippets as snippet>
    <script type="application/ld+json">${snippet?no_esc}</script>
    </#list>
</head>
<body>
<a class="skip" href="#main">Skip to content</a>

<header class="site-header">
    <div class="wrap">
        <a class="brand" href="/">
            <img src="/img/logo.png" alt="" width="32" height="32">
            <span>RN2KMP</span>
        </a>
        <nav class="nav" aria-label="Main">
            <#list site.nav as item>
            <a href="${item.path}"<#if layout.section == item.path> aria-current="true"</#if>>${item.label}</a>
            </#list>
        </nav>
        <a class="btn btn-ghost" href="${orgUrl}">
            <svg viewBox="0 0 16 16" width="16" height="16" aria-hidden="true"><path fill="currentColor" d="M8 0C3.58 0 0 3.58 0 8c0 3.54 2.29 6.53 5.47 7.59.4.07.55-.17.55-.38 0-.19-.01-.82-.01-1.49-2.01.37-2.53-.49-2.69-.94-.09-.23-.48-.94-.82-1.13-.28-.15-.68-.52-.01-.53.63-.01 1.08.58 1.23.82.72 1.21 1.87.87 2.33.66.07-.52.28-.87.51-1.07-1.78-.2-3.64-.89-3.64-3.95 0-.87.31-1.59.82-2.15-.08-.2-.36-1.02.08-2.12 0 0 .67-.21 2.2.82.64-.18 1.32-.27 2-.27s1.36.09 2 .27c1.53-1.04 2.2-.82 2.2-.82.44 1.1.16 1.92.08 2.12.51.56.82 1.27.82 2.15 0 3.07-1.87 3.75-3.65 3.95.29.25.54.73.54 1.48 0 1.07-.01 1.93-.01 2.2 0 .21.15.46.55.38A8.01 8.01 0 0016 8c0-4.42-3.58-8-8-8z"/></svg>
            GitHub
        </a>
    </div>
</header>

<main id="main">
    <#nested>
</main>

<footer class="site-footer">
    <div class="wrap">
        <div class="footer-brand">
            <a class="brand" href="/">
                <img src="/img/logo.png" alt="" width="28" height="28">
                <span>RN2KMP</span>
            </a>
            <p>Migrate a React Native app to Kotlin Multiplatform, one screen at a time. Open source. Each repository states its own license.</p>
        </div>
        <div class="footer-col">
            <h2>Explore</h2>
            <#list site.footerNav as item>
            <a href="${item.path}">${item.label}</a>
            </#list>
        </div>
        <div class="footer-col">
            <h2>Repositories</h2>
            <#list site.repositories as repo>
            <a href="${repo.url}">${repo.name}</a>
            </#list>
        </div>
        <div class="footer-col">
            <h2>Built on</h2>
            <a href="https://kotlinlang.org/docs/multiplatform.html">Kotlin Multiplatform</a>
            <a href="https://www.jetbrains.com/compose-multiplatform/">Compose Multiplatform</a>
        </div>
    </div>
    <div class="wrap footer-end">
        Built with <a href="https://kotlinlang.org">Kotlin</a> and <a href="https://ktor.io">Ktor</a> ·
        <a href="${orgUrl}/site">source</a>
    </div>
</footer>
<script src="/js/site.js?v=${assets}" defer></script>
</body>
</html>
</#macro>
