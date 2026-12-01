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
                <a class="btn btn-primary" href="/examples/">Try the demos <span aria-hidden="true">→</span></a>
                <a class="btn btn-ghost" href="/migration/">Read the migration guide</a>
            </div>
        </div>

        <div class="hero-visual">
            <div class="hero-logos" aria-hidden="true">
                <div class="tile tile-rn"><img src="/img/react.svg" alt="" width="96" height="96"></div>
                <svg class="hero-arrow" viewBox="0 0 64 24" width="64" height="24"><path d="M2 12h54M46 3l10 9-10 9" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round"/></svg>
                <div class="tile tile-kmp"><img src="/img/kotlin.svg" alt="" width="96" height="96"></div>
                <svg class="sparks" viewBox="0 0 60 50" width="60" height="50"><path d="M4 22l-1-18M24 28L36 12M36 40l20-6" fill="none" stroke="currentColor" stroke-width="3.5" stroke-linecap="round"/></svg>
            </div>

            <div class="hero-editor" data-hero-editor role="group" aria-label="RN2KMP code examples">
                <div data-hero-example>
                    <pre><code><span class="hero-editor-typing" style="--characters: 20">@ReactNativeFunction</span>
<span class="tk-k">fun</span> <span class="hero-editor-symbol">sayHello</span>(name: <span class="tk-t">String</span>) =
    <span class="tk-s">"Hello, $name!"</span></code></pre>
                </div>
                <div data-hero-example hidden>
                    <pre><code><span class="hero-editor-typing" style="--characters: 21">@ReactNativeComponent</span>
<span class="tk-a">@Composable</span>
<span class="tk-k">fun</span> <span class="hero-editor-symbol">App</span>() {
    Text(<span class="tk-s">"Hello from Compose"</span>)
}</code></pre>
                </div>
                <div data-hero-example hidden>
                    <pre><code><span class="hero-editor-typing hero-import-first" style="--characters: 24"><span class="tk-k">import</span> { <span class="hero-editor-symbol">App</span>, <span class="hero-editor-symbol">sayHello</span> }</span>
<span class="hero-editor-typing hero-import-second" style="--characters: 29">  <span class="tk-k">from</span> <span class="tk-s">'react-native-shared'</span>;</span></code></pre>
                </div>
                <button class="hero-editor-playback" type="button" data-hero-playback aria-label="Pause code examples" hidden>
                    <svg viewBox="0 0 16 16" width="14" height="14" aria-hidden="true">
                        <path class="hero-icon-pause" fill="currentColor" d="M4 3h3v10H4zm5 0h3v10H9z"/>
                        <path class="hero-icon-play" fill="currentColor" d="M5 3l8 5-8 5z"/>
                    </svg>
                </button>
            </div>
        </div>
    </div>
</section>

<section class="section" id="proof">
    <div class="wrap">
        <div class="section-head">
            <p class="eyebrow">The proof</p>
            <h2>A Compose screen, inside a React Native app.</h2>
            <p>
                Start with a Kotlin function and a Compose component in Expo, or run the Pokédex to see how individual
                screens can move to Compose while React Native keeps navigation.
            </p>
        </div>
        <div class="proof">
            <iframe
                class="proof-video"
                src="https://www.youtube-nocookie.com/embed/di79_nWIldA"
                title="Migrating One React Native Screen to Compose Multiplatform | RN2KMP Demo"
                width="640"
                height="360"
                loading="lazy"
                referrerpolicy="strict-origin-when-cross-origin"
                allow="encrypted-media; picture-in-picture; web-share"
                allowfullscreen
            ></iframe>
            <div class="cards">
                <div class="proof-side card">
                    <h3>Pokédex migration demo</h3>
                    <p>Switch the list and detail screens between React Native and Compose, and see how Expo Router keeps the same routes.</p>
                    <a class="more" href="/examples/#migration-demo">Run the Pokédex →</a>
                </div>
                <div class="proof-side card">
                    <h3>Installation demo</h3>
                    <p>Call <code>sayHello</code> from TypeScript and render a Compose component through the generated npm package.</p>
                    <a class="more" href="/examples/#installation-demo">Run the installation demo →</a>
                </div>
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
                <h3>Run the demos</h3>
                <p>Try the minimal setup or explore a list-to-detail migration in the Pokédex.</p>
            </a>
            <a class="card card-link" href="/docs/getting-started/">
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
        <div class="skills-install">
            <h3><a class="more" href="/skills/">Or start migrating with your favorite agent</a></h3>
            <figure class="code">
                <figcaption>
                    <span>bash</span>
                    <button class="copy" type="button" data-copy>Copy</button>
                </figcaption>
                <pre><code>npx skills add rn2kmp/skills</code></pre>
            </figure>
        </div>
    </div>
</section>

<section class="section" id="join">
    <div class="wrap">
        <div class="join">
            <p>Everything is open source. Read the code, try the demos, and open an issue or a pull request.</p>
            <a class="btn btn-primary" href="${orgUrl}">View on GitHub <span aria-hidden="true">→</span></a>
        </div>
    </div>
</section>

</@l.page>
