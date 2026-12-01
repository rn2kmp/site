package dev.rn2kmp.website.presentation.routes

import dev.rn2kmp.website.data.Site
import dev.rn2kmp.website.domain.Page
import dev.rn2kmp.website.presentation.views.HomeView
import dev.rn2kmp.website.presentation.views.LayoutView
import dev.rn2kmp.website.presentation.views.PageView
import dev.rn2kmp.website.presentation.views.toLink
import io.ktor.http.*
import io.ktor.server.freemarker.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

private val sectionTitles = mapOf(
    "migration" to "Migration",
    "docs" to "Docs",
    "examples" to "Examples",
    "skills" to "Skills",
    "ecosystem" to "Ecosystem",
    "benchmarks" to "Benchmarks",
    "case-studies" to "Case studies",
    "blog" to "Blog",
    "changelog" to "Changelog",
)

// The Markdown and its syntax highlighting stay pre-rendered. Only the version is substituted per request.
private const val GRADLE_PLUGIN_VERSION_PLACEHOLDER = "{{rn2kmpGradlePluginVersion}}"

fun Route.pageRoutes(pages: List<Page>, gradlePluginVersion: suspend () -> String?) {

    get("/") {
        call.respond(
            FreeMarkerContent(
                "home.ftl",
                mapOf(
                    "view" to HomeView(
                        LayoutView(
                            title = "${Site.NAME} — ${Site.TAGLINE}",
                            description = Site.DESCRIPTION,
                            canonical = "${Site.BASE_URL}/",
                            section = "",
                            snippets = listOf(softwareSnippet()),
                        )
                    )
                )
            )
        )
    }

    pages.forEach { page ->
        // The pages are served with a trailing slash, and the other form is kept alive with a redirect.
        get(page.path.trimEnd('/')) {
            call.respondRedirect(page.path, permanent = true)
        }
        get(page.path) {
            val view = page.toView(pages)
            val resolvedView = if (GRADLE_PLUGIN_VERSION_PLACEHOLDER in view.html) {
                val version = gradlePluginVersion() ?: "REPLACE_WITH_VERSION"
                view.copy(html = view.html.replace(GRADLE_PLUGIN_VERSION_PLACEHOLDER, version))
            } else {
                view
            }
            call.respond(FreeMarkerContent(page.template, mapOf("view" to resolvedView)))
        }
    }

    get("/sitemap.xml") {
        val urls = listOf("${Site.BASE_URL}/") + pages.map { Site.BASE_URL + it.path }
        call.respondText(contentType = ContentType.Text.Xml) {
            buildString {
                appendLine("""<?xml version="1.0" encoding="UTF-8"?>""")
                appendLine("""<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">""")
                urls.forEach { appendLine("  <url><loc>$it</loc></url>") }
                appendLine("</urlset>")
            }
        }
    }
}

private fun Page.toView(all: List<Page>): PageView {
    val sectionPages = all.filter { it.section == section }.sortedWith(compareBy({ it.order }, { it.path }))
    // The sidebar and the previous/next links only make sense for sections that hold several pages.
    val sequence = sectionPages.filter { it.template == "page.ftl" }
    val position = sequence.indexOfFirst { it.path == path }
    val articles = if (template == "articles.ftl") Site.articles else emptyList()

    return PageView(
        layout = LayoutView(
            title = title,
            description = description,
            canonical = Site.BASE_URL + path,
            section = "/$section/",
            snippets = listOf(breadcrumbSnippet(this, sectionPages)),
        ),
        title = title,
        description = description,
        html = html,
        toc = toc,
        sectionTitle = sectionTitles.getValue(section),
        sectionPath = "/$section/",
        siblings = if (sequence.size > 1) sequence.map { it.toLink(it.path == path) } else emptyList(),
        previous = sequence.getOrNull(position - 1)?.toLink(),
        next = sequence.getOrNull(position + 1)?.takeIf { position >= 0 }?.toLink(),
        date = date,
        articles = articles,
    )
}

private fun softwareSnippet() = """{"@context":"https://schema.org","@type":"SoftwareSourceCode","name":"${Site.NAME}","description":"${Site.DESCRIPTION}","codeRepository":"${Site.GITHUB_ORG}","programmingLanguage":"Kotlin","license":"https://www.apache.org/licenses/LICENSE-2.0"}"""

private fun breadcrumbSnippet(page: Page, sectionPages: List<Page>): String {
    val ancestors = sectionPages
        .filter { page.path.startsWith(it.path) }
        .sortedBy { it.path.length }
        .map { entry ->
            val label = if (entry.path == "/${page.section}/") sectionTitles.getValue(page.section) else entry.navTitle
            label to entry.path
        }
    val items = (listOf("Home" to "/") + ancestors).mapIndexed { index, (name, path) ->
        """{"@type":"ListItem","position":${index + 1},"name":"${name.replace("\"", "'")}","item":"${Site.BASE_URL}$path"}"""
    }
    return """{"@context":"https://schema.org","@type":"BreadcrumbList","itemListElement":[${items.joinToString(",")}]}"""
}
