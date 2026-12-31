package dev.rn2kmp.website.infrastructure

import dev.rn2kmp.website.domain.Page
import dev.rn2kmp.website.domain.TocEntry
import org.commonmark.ext.gfm.tables.TablesExtension
import org.commonmark.node.*
import org.commonmark.parser.Parser
import org.commonmark.renderer.NodeRenderer
import org.commonmark.renderer.html.HtmlNodeRendererContext
import org.commonmark.renderer.html.HtmlRenderer
import java.util.IdentityHashMap

/**
 * Turns the Markdown files of `resources/content` into [Page]s, once, at startup.
 *
 * A file starts with a small front matter (`key: value` lines between two `---` lines). Raw HTML is passed through
 * on purpose: the content is ours, and it lets a page use the cards and callouts of the stylesheet.
 */
object MarkdownPages {

    /**
     * A classpath cannot be listed once packaged in a jar, so the files are declared here.
     * A test checks that each of them exists and that every page has a unique path.
     */
    val files = listOf(
        "docs/index.md",
        "docs/getting-started.md",
        "docs/installation.md",
        "docs/web.md",
        "docs/annotations.md",
        "docs/supported-types.md",
        "docs/configuration.md",
        "docs/troubleshooting.md",
        "docs/how-it-works.md",
        "migration/index.md",
        "migration/compare.md",
        "migration/planning.md",
        "migration/business-logic.md",
        "migration/components.md",
        "migration/screens.md",
        "migration/navigation.md",
        "migration/state-management.md",
        "migration/removing-react-native.md",
        "ecosystem/index.md",
        "ecosystem/camera.md",
        "ecosystem/networking.md",
        "ecosystem/storage.md",
        "ecosystem/animations.md",
        "ecosystem/localization.md",
        "ecosystem/ui.md",
        "ecosystem/charts.md",
        "examples/index.md",
        "skills/index.md",
        "benchmarks/index.md",
        "case-studies/index.md",
        "blog/index.md",
        "changelog/index.md",
    )

    private val extensions = listOf(TablesExtension.create())
    private val parser = Parser.builder().extensions(extensions).build()

    fun loadAll(): List<Page> = files.map { load(it) }

    fun load(file: String): Page {
        val raw = MarkdownPages::class.java.classLoader.getResourceAsStream("content/$file")
            ?.bufferedReader()?.readText()
            ?: error("Missing content file: $file")
        val (meta, body) = frontMatter(raw, file)

        val document = parser.parse(body)
        val ids = headingIds(document)
        val toc = ids.entries
            .filter { it.key.level in 2..3 }
            .sortedBy { it.value.second }
            .map { TocEntry(it.value.first, textOf(it.key), it.key.level) }

        val html = HtmlRenderer.builder()
            .extensions(extensions)
            .nodeRendererFactory { context -> ContentRenderer(context, ids) }
            .build()
            .render(document)

        val segments = file.removeSuffix(".md").split('/')
        val isIndex = segments.last() == "index"
        val path = "/" + segments.filterNot { it == "index" }.joinToString("/") + "/"
        val title = meta["title"] ?: error("$file has no title")
        return Page(
            path = path,
            section = segments.first(),
            title = title,
            description = meta["description"] ?: error("$file has no description"),
            order = meta["order"]?.toInt() ?: 100,
            date = meta["date"],
            navTitle = meta["nav"] ?: title,
            template = meta["template"] ?: "page.ftl",
            html = html,
            toc = toc,
            isIndex = isIndex,
        )
    }

    private fun frontMatter(raw: String, file: String): Pair<Map<String, String>, String> {
        val lines = raw.lines()
        require(lines.firstOrNull() == "---") { "$file must start with a front matter" }
        val end = lines.drop(1).indexOf("---") + 1
        require(end > 0) { "$file has an unterminated front matter" }
        val meta = lines.subList(1, end).filter { it.isNotBlank() }.associate {
            it.substringBefore(':').trim() to it.substringAfter(':').trim()
        }
        return meta to lines.drop(end + 1).joinToString("\n")
    }

    /**
     * The anchor of each heading, unique within the page, with its position to keep the document order.
     */
    private fun headingIds(document: Node): IdentityHashMap<Heading, Pair<String, Int>> {
        val result = IdentityHashMap<Heading, Pair<String, Int>>()
        val used = mutableSetOf<String>()
        var position = 0
        document.accept(object : AbstractVisitor() {
            override fun visit(heading: Heading) {
                val base = slug(textOf(heading))
                var id = base
                var suffix = 2
                while (!used.add(id)) id = "$base-${suffix++}"
                result[heading] = id to position++
            }
        })
        return result
    }

    private fun textOf(node: Node): String {
        val out = StringBuilder()
        node.accept(object : AbstractVisitor() {
            override fun visit(text: Text) {
                out.append(text.literal)
            }

            override fun visit(code: Code) {
                out.append(code.literal)
            }
        })
        return out.toString()
    }

    fun slug(text: String) = text.lowercase()
        .replace(Regex("[^a-z0-9]+"), "-")
        .trim('-')
        .ifEmpty { "section" }

    /**
     * Headings with an anchor, and code blocks wrapped for the stylesheet and highlighted on the server.
     */
    private class ContentRenderer(
        private val context: HtmlNodeRendererContext,
        private val ids: IdentityHashMap<Heading, Pair<String, Int>>,
    ) : NodeRenderer {
        override fun getNodeTypes() = setOf(Heading::class.java, FencedCodeBlock::class.java)

        override fun render(node: Node) {
            val html = context.writer
            when (node) {
                is Heading -> {
                    val id = ids.getValue(node).first
                    html.line()
                    html.tag("h${node.level}", mapOf("id" to id))
                    var child = node.firstChild
                    while (child != null) {
                        val next = child.next
                        context.render(child)
                        child = next
                    }
                    html.raw("<a class=\"anchor\" href=\"#$id\" aria-label=\"Link to this section\">#</a>")
                    html.tag("/h${node.level}")
                    html.line()
                }

                is FencedCodeBlock -> {
                    val language = node.info.trim().substringBefore(' ').ifEmpty { null }
                    val code = node.literal.trimEnd('\n')
                    html.line()
                    html.raw("<figure class=\"code\">")
                    html.raw("<figcaption><span>${Highlighter.escape(language ?: "text")}</span>")
                    html.raw("<button type=\"button\" class=\"copy\" data-copy>Copy</button></figcaption>")
                    html.raw("<pre><code>${Highlighter.highlight(code, language)}</code></pre>")
                    html.raw("</figure>")
                    html.line()
                }
            }
        }
    }
}
