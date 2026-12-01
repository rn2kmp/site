package dev.rn2kmp.website.presentation.views

import dev.rn2kmp.website.data.Article
import dev.rn2kmp.website.data.NavItem
import dev.rn2kmp.website.data.Repository
import dev.rn2kmp.website.domain.Page
import dev.rn2kmp.website.domain.TocEntry

/**
 * Everything below is what the templates see. Freemarker is happier with plain types than with domain objects,
 * and it keeps the templates free of any logic.
 */

data class LayoutView(
    val title: String,
    val description: String,
    val canonical: String,
    /** The section of the main navigation to highlight, as a path prefix, or empty. */
    val section: String,
    val snippets: List<String>,
)

data class SiteView(
    val nav: List<NavItem>,
    val footerNav: List<NavItem>,
    val repositories: List<Repository>,
)

data class HomeView(val layout: LayoutView)

data class PageLinkView(val title: String, val path: String, val active: Boolean, val date: String?, val description: String)

data class PageView(
    val layout: LayoutView,
    val title: String,
    val description: String,
    val html: String,
    val toc: List<TocEntry>,
    val sectionTitle: String,
    val sectionPath: String,
    /** The pages of the section, for the sidebar. Empty when the section has a single page. */
    val siblings: List<PageLinkView>,
    val previous: PageLinkView?,
    val next: PageLinkView?,
    val date: String?,
    /** The articles of the listing page, newest first. */
    val articles: List<Article>,
)

data class ErrorPageView(val layout: LayoutView, val status: String, val message: String)

fun Page.toLink(active: Boolean = false) = PageLinkView(navTitle, path, active, date, description)
