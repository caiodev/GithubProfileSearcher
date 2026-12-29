plugins {
    id("kotlinJvm")
    id("quality")
}

dependencies {
    implementation(projects.modules.common.utils) { because("Utils Module") }
    implementation(deps.bundles.koinJvm)
    testImplementation(projects.modules.common.testing.jvm) { because("JVM Testing Module") }
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.domain"
