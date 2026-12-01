package dev.rn2kmp.website

import dev.rn2kmp.website.infrastructure.Highlighter
import dev.rn2kmp.website.infrastructure.MarkdownPages
import dev.rn2kmp.website.presentation.config.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.testing.*
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

private fun Application.testModule(gradlePluginVersion: suspend () -> String? = { null }) {
    val pages = MarkdownPages.loadAll()
    configureMonitoring()
    configureTemplating()
    configureErrorHandling()
    configureRouting(pages, gradlePluginVersion)
}

class ApplicationTest {

    private val pages = MarkdownPages.loadAll()

    @Test
    fun `every page has a unique path and its own metadata`() {
        assertEquals(pages.size, pages.map { it.path }.toSet().size)
        pages.forEach {
            assertTrue(it.path.startsWith("/") && it.path.endsWith("/"), it.path)
            assertTrue(it.title.isNotBlank() && it.description.isNotBlank(), it.path)
            assertTrue(it.description.length <= 200, "${it.path}: keep descriptions short for search results")
        }
    }

    @Test
    fun `the launch pages exist`() = testApplication {
        application { testModule() }
        val expected = listOf("/", "/migration/", "/migration/navigation/", "/docs/", "/docs/quickstart/", "/examples/", "/skills/", "/articles/")
        expected.forEach { path ->
            val response = client.get(path)
            assertEquals(HttpStatusCode.OK, response.status, path)
            assertContains(response.bodyAsText(), "<title>", message = path)
        }
    }

    @Test
    fun `the skills page shows installation and is active in navigation`() = testApplication {
        application { testModule() }
        val body = client.get("/skills/").bodyAsText()
        assertContains(body, "href=\"/skills/\" aria-current=\"true\">Skills")
        assertContains(body.replace(Regex("<[^>]+>"), ""),
            "npx skills add rn2kmp/skills --skill react-native-to-kmp -a claude-code -a codex -y")
        assertContains(body, "https://github.com/rn2kmp/skills/blob/main/skills/react-native-to-kmp/SKILL.md")
    }

    @Test
    fun `the quickstart uses the published plugin version and examples link to both demo repositories`() = testApplication {
        var lookups = 0
        application {
            testModule {
                lookups++
                "1.2.3"
            }
        }

        val examples = client.get("/examples/").bodyAsText()
        assertContains(examples, "id=\"installation-demo\"")
        assertContains(examples, "id=\"migration-demo\"")
        assertContains(examples, "https://github.com/rn2kmp/demo/blob/main/kotlin-multiplatform-app/shared/build.gradle.kts")
        assertContains(examples, "https://github.com/rn2kmp/demo-pokedex/blob/main/kotlin-multiplatform-app/shared/build.gradle.kts")
        assertEquals(0, lookups)

        val quickstart = client.get("/docs/quickstart/").bodyAsText()
        assertContains(quickstart, "&quot;1.2.3&quot;")
        assertFalse(quickstart.contains("{{rn2kmpGradlePluginVersion}}"))
        assertEquals(1, lookups)
    }

    @Test
    fun `the quickstart links to a published release when Central is unavailable`() = testApplication {
        application { testModule() }
        val response = client.get("/docs/quickstart/")
        assertEquals(HttpStatusCode.OK, response.status)
        val body = response.bodyAsText()
        assertContains(body, "&quot;REPLACE_WITH_VERSION&quot;")
        assertContains(body, "https://central.sonatype.com/artifact/dev.rn2kmp/dev.rn2kmp.gradle.plugin")
    }

    @Test
    fun `the home page makes the promise and has both calls to action`() = testApplication {
        application { testModule() }
        val body = client.get("/").bodyAsText()
        assertContains(body, "one screen at a time")
        assertContains(body, "Try the demos")
        assertContains(body, "/examples/#installation-demo")
        assertContains(body, "/examples/#migration-demo")
        assertContains(body, "Read the migration guide")
        assertContains(body, "/img/react.svg")
        assertContains(body, "/img/kotlin.svg")
    }

    @Test
    fun `a page without trailing slash redirects to the canonical one`() = testApplication {
        application { testModule() }
        val client = createClient { followRedirects = false }
        val response = client.get("/docs/quickstart")
        assertEquals(HttpStatusCode.MovedPermanently, response.status)
        assertEquals("/docs/quickstart/", response.headers[HttpHeaders.Location])
    }

    @Test
    fun `an unknown page is a 404 with the site layout`() = testApplication {
        application { testModule() }
        val response = client.get("/nope/")
        assertEquals(HttpStatusCode.NotFound, response.status)
        assertContains(response.bodyAsText(), "does not exist")
    }

    @Test
    fun `the sitemap lists every page`() = testApplication {
        application { testModule() }
        val body = client.get("/sitemap.xml").bodyAsText()
        assertContains(body, "https://rn2kmp.dev/")
        pages.forEach { assertContains(body, "https://rn2kmp.dev${it.path}") }
    }

    @Test
    fun `static assets are served`() = testApplication {
        application { testModule() }
        listOf("/css/styles.css", "/img/logo.png", "/favicon.png", "/img/react.svg", "/img/kotlin.svg", "/img/og.png", "/robots.txt", "/js/site.js")
            .forEach { assertEquals(HttpStatusCode.OK, client.get(it).status, it) }
    }

    @Test
    fun `internal links point to existing pages and anchors`() {
        val paths = pages.associateBy { it.path }
        val link = Regex("""href="(/[^"#]*)(?:#([^"]*))?"""")
        val markdownLink = Regex("""\]\((/[^)#]*)(?:#([^)]*))?\)""")
        val known = setOf("/", "/migration/", "/docs/", "/examples/", "/articles/")
        MarkdownPages.files.forEach { file ->
            val page = MarkdownPages.load(file)
            val source = MarkdownPages::class.java.classLoader.getResourceAsStream("content/$file")!!
                .bufferedReader().readText()
            (link.findAll(source) + markdownLink.findAll(source)).forEach { match ->
                val target = match.groupValues[1]
                if (target.contains('.')) return@forEach // static file
                val targetPage = paths[target]
                assertTrue(targetPage != null || target in known, "${page.path} links to missing $target")
                val anchor = match.groupValues[2]
                if (anchor.isNotEmpty() && targetPage != null) {
                    assertTrue(targetPage.toc.any { it.id == anchor }, "${page.path} links to missing anchor $target#$anchor")
                }
            }
        }
    }

    @Test
    fun `code blocks are highlighted and escaped`() {
        val html = Highlighter.highlight("""@Composable fun A(x: String) = "<b>" // hi""", "kotlin")
        assertContains(html, "tk-a")
        assertContains(html, "tk-k")
        assertContains(html, "tk-c")
        assertContains(html, "&lt;b&gt;")
        assertFalse(html.contains("<b>"))
    }
}
