pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// Force TLS 1.2 and disable HTTP/2 to fix AEADBadTagException / Tag mismatch
System.setProperty("https.protocols", "TLSv1.2")
System.setProperty("jdk.tls.client.protocols", "TLSv1.2")
System.setProperty("http.http2.enabled", "false")

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "GramaSanjeevini"
include(":app")
