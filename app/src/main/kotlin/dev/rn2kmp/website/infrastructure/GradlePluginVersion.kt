package dev.rn2kmp.website.infrastructure

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.future.await
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.slf4j.LoggerFactory
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration as JavaDuration
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.TimeSource

internal class GradlePluginVersion(
    private val fetch: suspend () -> String = ::fetchRelease,
    private val ttl: Duration = 24.hours,
    private val retryDelay: Duration = 30.minutes,
) {
    private val mutex = Mutex()
    private var version: String? = null
    private var refreshAt = TimeSource.Monotonic.markNow()

    suspend fun latest(): String? = mutex.withLock {
        if (refreshAt.hasNotPassedNow()) return@withLock version

        try {
            version = fetch()
            refreshAt = TimeSource.Monotonic.markNow() + ttl
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            logger.warn("Could not refresh the RN2KMP Gradle plugin version: {}", exception.message)
            refreshAt = TimeSource.Monotonic.markNow() + retryDelay
        }
        version
    }

    private companion object {
        val logger = LoggerFactory.getLogger(GradlePluginVersion::class.java)
        val client by lazy { HttpClient.newBuilder().connectTimeout(JavaDuration.ofSeconds(2)).build() }
        val metadata = URI.create("https://repo.maven.apache.org/maven2/dev/rn2kmp/dev.rn2kmp.gradle.plugin/maven-metadata.xml")
        val timeout = JavaDuration.ofSeconds(3)

        // The value is inserted into a highlighted Gradle snippet in the server-rendered HTML.
        val release = Regex("""<release>\s*([0-9][A-Za-z0-9._-]*)\s*</release>""")

        suspend fun fetchRelease(): String {
            val request = HttpRequest.newBuilder(metadata).timeout(timeout).build()
            val response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).await()
            if (response.statusCode() != 200) throw IOException("Maven Central HTTP ${response.statusCode()}")
            return release.find(response.body())?.groupValues?.get(1)
                ?: throw IOException("Maven Central did not return a release version")
        }
    }
}
