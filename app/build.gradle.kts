plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.ktor)
    application
}

application {
    mainClass.set("dev.rn2kmp.website.ApplicationKt")

    val isDevelopment: Boolean = project.ext.has("development")
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=$isDevelopment")
}

ktor {
    docker {
        jreVersion.set(JavaVersion.VERSION_21)
        localImageName.set("rn2kmp/site")
        findProperty("imageTag")?.let { imageTag.set(it.toString()) }

        // Published as rn2kmp/site on Docker Hub.
        externalRegistry.set(
            io.ktor.plugin.features.DockerImageRegistry.dockerHub(
                appName = provider { "site" },
                username = provider { "rn2kmp" },
                password = providers.environmentVariable("DOCKER_HUB_PASSWORD")
            )
        )
    }
}

dependencies {
    implementation(libs.ktor.serverCore)
    implementation(libs.ktor.serverNetty)
    implementation(libs.ktor.serverFreemarker)
    implementation(libs.ktor.serverStatusPages)
    implementation(libs.ktor.serverCallLogging)
    implementation(libs.ktor.serverCompression)
    implementation(libs.ktor.serverAutoHeadResponse)
    implementation(libs.ktor.serverCachingHeaders)
    implementation(libs.ktor.serverDefaultHeaders)
    implementation(libs.ktor.serverPartialContent)

    implementation(libs.commonmark)
    implementation(libs.commonmark.gfmTables)

    implementation(libs.logback)

    testImplementation(libs.ktor.serverTestHost)
    testImplementation(libs.kotlin.testJunit5)
}

tasks.test {
    useJUnitPlatform()
}
