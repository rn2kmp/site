package dev.rn2kmp.website

import dev.rn2kmp.website.infrastructure.GradlePluginVersion
import dev.rn2kmp.website.infrastructure.MarkdownPages
import dev.rn2kmp.website.presentation.config.configureErrorHandling
import dev.rn2kmp.website.presentation.config.configureMonitoring
import dev.rn2kmp.website.presentation.config.configureRouting
import dev.rn2kmp.website.presentation.config.configureTemplating
import io.ktor.server.application.*
import io.ktor.server.netty.*

/**
 * Main entry point of the application.
 */
fun main(args: Array<String>): Unit = EngineMain.main(args)

/**
 * Ktor application module.
 */
fun Application.module() {
    val pages = MarkdownPages.loadAll()
    configureMonitoring()
    configureTemplating()
    configureErrorHandling()
    configureRouting(pages, GradlePluginVersion()::latest)
}
