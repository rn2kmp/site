<#import "layout.ftl" as l>
<@l.page view.layout>

<section class="hero">
    <div class="wrap hero-grid">
        <div class="hero-copy">
            <p class="eyebrow">Open source · Kotlin Multiplatform · React Native</p>
            <h1>
                Migrate your <span class="grad-cyan">React Native</span> app to
                <span class="grad-violet">Kotlin Multiplatform</span>, one screen at a time.
            </h1>
            <p class="lead">
                RN2KMP generates the bridge. You keep shipping your React Native app, and move to Compose
                Multiplatform at your own pace, without a rewrite.
            </p>
            <div class="actions">
                <a class="btn btn-primary" href="/examples/">Try the demo <span aria-hidden="true">→</span></a>
                <a class="btn btn-ghost" href="/migration/">Read the migration guide</a>
            </div>
        </div>

        <div class="hero-visual" aria-hidden="true">
            <div class="tile tile-rn"><img src="/img/react.svg" alt="" width="96" height="96"></div>
            <svg class="hero-arrow" viewBox="0 0 64 24" width="64" height="24"><path d="M2 12h54M46 3l10 9-10 9" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round"/></svg>
            <div class="tile tile-kmp"><img src="/img/kotlin.svg" alt="" width="96" height="96"></div>
            <svg class="sparks" viewBox="0 0 60 50" width="60" height="50"><path d="M4 22l-1-18M24 28L36 12M36 40l20-6" fill="none" stroke="currentColor" stroke-width="3.5" stroke-linecap="round"/></svg>
        </div>
    </div>
</section>

<section class="section" id="proof">
    <div class="wrap">
        <div class="section-head">
            <p class="eyebrow">The proof</p>
            <h2>A Compose screen, inside a React Native app.</h2>
            <p>
                The demo is a plain Expo app and a plain Kotlin Multiplatform app. A Gradle task links them: Kotlin
                functions become TypeScript functions, and <code>@Composable</code> functions become React components.
                It is small on purpose: run it in a few commands and see the result.
            </p>
        </div>
        <div class="proof">
            <div class="proof-side card">
                <h3>What the demo shows today</h3>
                <ul class="checks">
                    <li>A Kotlin function, <code>sayHello</code>, called from TypeScript</li>
                    <li>A Compose screen rendered inside a React Native route</li>
                    <li>One Gradle task, one <code>npm install</code>, one import</li>
                </ul>
                <p class="proof-note">Not in the demo yet: a React Native list opening a Compose detail and coming back. The diagram below describes that flow.</p>
                <a class="more" href="/examples/">Run the demo →</a>
            </div>
        </div>
    </div>
</section>

<section class="section" id="how">
    <div class="wrap">
        <div class="section-head">
            <p class="eyebrow">The mechanism</p>
            <h2>The plugin generates, Fabric hosts, React Native navigates.</h2>
        </div>

        <div class="mechanism">
            <div class="mech-build card">
                <h3>At build time</h3>
                <ol class="flow">
                    <li><strong>Annotated Kotlin</strong><span><code>@ReactNativeComponent</code> on a composable</span></li>
                    <li><strong>Gradle plugin and compiler</strong><span>KSP reads it, three backends write the code</span></li>
                    <li><strong>An npm package</strong><span>TypeScript, TurboModule, Fabric, Android and iOS</span></li>
                </ol>
            </div>
            <div class="mech-run card">
                <h3>At runtime</h3>
                <div class="runtime">
                    <div class="router">
                        <strong>React Native router</strong>
                        <span>Routes, back button, deep links</span>
                    </div>
                    <div class="screens">
                        <div class="screen screen-rn"><small>Screen</small>List<span>React Native</span></div>
                        <div class="screen screen-kmp"><small>Screen</small>Detail<span>Compose, in a Fabric view</span></div>
                    </div>
                    <p class="runtime-note">Compose sends an event, the router decides where to go.</p>
                </div>
            </div>
        </div>
        <p class="more-line"><a class="more" href="/migration/navigation/">Who controls what, in detail →</a></p>
    </div>
</section>

<section class="section" id="explore">
    <div class="wrap">
        <div class="section-head">
            <p class="eyebrow">Next steps</p>
            <h2>Try it, then bring it to your app.</h2>
        </div>
        <div class="cards cards-3">
            <a class="card card-link" href="/examples/">
                <span class="icon">1</span>
                <h3>Run the demo</h3>
                <p>Clone a ready-made React Native app that renders a Compose component, and run it.</p>
            </a>
            <a class="card card-link" href="/docs/quickstart/">
                <span class="icon">2</span>
                <h3>Add RN2KMP to your app</h3>
                <p>Connect your own Kotlin Multiplatform module and React Native app, from the requirements to the build.</p>
            </a>
            <a class="card card-link" href="/migration/">
                <span class="icon">3</span>
                <h3>Read the migration guide</h3>
                <p>Pick the first screen, keep React Native navigation, ship the slice and plan the way back.</p>
            </a>
        </div>
    </div>
</section>

<section class="section" id="join">
    <div class="wrap">
        <div class="join">
            <p>Everything is open source. Read the code, try the demo, and open an issue or a pull request.</p>
            <a class="btn btn-primary" href="${orgUrl}">View on GitHub <span aria-hidden="true">→</span></a>
        </div>
    </div>
</section>

</@l.page>
