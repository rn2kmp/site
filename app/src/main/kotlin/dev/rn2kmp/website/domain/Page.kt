package dev.rn2kmp.website.domain

/**
 * A page written in Markdown, already rendered.
 */
data class Page(
    /** Public path, always with a trailing slash: `/docs/getting-started/`. */
    val path: String,
    /** First path segment: `docs`. */
    val section: String,
    val title: String,
    val description: String,
    /** Sorts the pages of a section in the sidebar. */
    val order: Int,
    /** Only set on articles, `yyyy-MM-dd`. */
    val date: String?,
    /** Short label in the sidebar, the title by default. */
    val navTitle: String,
    /** Name of the Freemarker template that renders it. */
    val template: String,
    val html: String,
    val toc: List<TocEntry>,
    val isIndex: Boolean,
)

data class TocEntry(val id: String, val text: String, val level: Int)
