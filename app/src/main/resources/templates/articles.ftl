<#import "layout.ftl" as l>
<@l.page view.layout>

<div class="wrap narrow">
    <article class="prose">
        <p class="eyebrow">${view.sectionTitle}</p>
        <h1>${view.title}</h1>
        <p class="lead">${view.description}</p>
        ${view.html?no_esc}
    </article>

    <div class="article-list">
        <#list view.articles as article>
        <a class="card article-card" href="${article.url}" rel="noopener">
            <p class="article-meta"><time datetime="${article.date}">${article.date}</time> · ${article.author}</p>
            <h2>${article.title}</h2>
            <p>${article.description}</p>
            <span class="more">Read on Medium ↗</span>
        </a>
        <#else>
        <p class="empty">No article yet. The first ones are coming.</p>
        </#list>
    </div>
</div>

</@l.page>
