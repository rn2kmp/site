<#import "layout.ftl" as l>
<@l.page view.layout>

<div class="wrap doc-layout<#if !view.siblings?has_content> no-sidebar</#if>">
    <#if view.siblings?has_content>
    <aside class="sidebar" aria-label="${view.sectionTitle}">
        <a class="sidebar-title" href="${view.sectionPath}">${view.sectionTitle}</a>
        <nav>
            <#list view.siblings as link>
            <a href="${link.path}"<#if link.active> aria-current="page"</#if>>${link.title}</a>
            </#list>
        </nav>
    </aside>
    </#if>

    <article class="prose">
        <p class="eyebrow">${view.sectionTitle}</p>
        <h1>${view.title}</h1>
        <p class="lead">${view.description}</p>
        <#if view.toc?size gt 1>
        <details class="toc-mobile">
            <summary>On this page</summary>
            <nav>
                <#list view.toc as entry>
                <a class="toc-${entry.level}" href="#${entry.id}">${entry.text}</a>
                </#list>
            </nav>
        </details>
        </#if>
        ${view.html?no_esc}

        <#if view.previous?? || view.next??>
        <nav class="pager" aria-label="Pagination">
            <#if view.previous??><a class="pager-prev" href="${view.previous.path}"><small>Previous</small>${view.previous.title}</a><#else><span></span></#if>
            <#if view.next??><a class="pager-next" href="${view.next.path}"><small>Next</small>${view.next.title}</a></#if>
        </nav>
        </#if>
    </article>

    <#if view.toc?size gt 1>
    <aside class="toc" aria-label="On this page">
        <h2>On this page</h2>
        <#list view.toc as entry>
        <a class="toc-${entry.level}" href="#${entry.id}">${entry.text}</a>
        </#list>
    </aside>
    </#if>
</div>

</@l.page>
