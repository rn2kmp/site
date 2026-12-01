package dev.rn2kmp.website

import dev.rn2kmp.website.infrastructure.GradlePluginVersion
import kotlinx.coroutines.runBlocking
import java.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration

class GradlePluginVersionTest {
    @Test
    fun `a cached release avoids repeated requests to Central`() = runBlocking {
        var attempts = 0
        val versions = GradlePluginVersion(fetch = {
            attempts++
            "1.2.3"
        })

        assertEquals("1.2.3", versions.latest())
        assertEquals("1.2.3", versions.latest())
        assertEquals(1, attempts)
    }

    @Test
    fun `a failed refresh keeps the previous release and backs off`() = runBlocking {
        var attempts = 0
        val versions = GradlePluginVersion(ttl = Duration.ZERO, fetch = {
            if (++attempts == 1) "1.2.3" else throw IOException("Central unavailable")
        })

        assertEquals("1.2.3", versions.latest())
        assertEquals("1.2.3", versions.latest())
        assertEquals("1.2.3", versions.latest())
        assertEquals(2, attempts)
    }
}
