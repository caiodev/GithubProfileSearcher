plugins {
    id("kotlinJvm")
    id("quality")
}

dependencies {
    testImplementation(projects.modules.common.testing.jvm) { because("JVM Testing") }
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.utils"
