plugins {
    id("androidComposeLibrary")
    id("quality")
}

android {
    buildFeatures { compose = true }
    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.profile"
}

dependencies {
    implementation(projects.modules.common.data) { because("Data Module") }
    implementation(projects.modules.common.di) { because("DI Module") }
    implementation(projects.modules.common.domain) { because("Domain Module") }
    implementation(projects.modules.common.resources) { because("Resources Module") }
    implementation(projects.modules.common.ui) { because("UI Module") }
    implementation(projects.modules.common.utils) { because("Utils Module") }
    androidTestImplementation(projects.modules.common.testing.instrumented) { because("Android Testing Module") }
    testImplementation(projects.modules.common.testing.jvm) { because("JVM Testing Module") }
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.profile"
