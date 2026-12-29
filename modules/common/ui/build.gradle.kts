plugins {
    id("androidComposeLibrary")
    id("quality")
}

android {
    buildFeatures {
        compose = true
        viewBinding = true
    }
    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui"
}

dependencies {
    implementation(projects.modules.common.di) { because("DI Module") }
    implementation(projects.modules.common.domain) { because("Domain Module") }
    implementation(projects.modules.common.resources) { because("Resources Module") }
    implementation(projects.modules.common.utils) { because("Utils Module") }
    androidTestImplementation(projects.modules.common.testing.instrumented) { because("Android Testing Module") }
    testImplementation(projects.modules.common.testing.jvm) { because("JVM Testing Module") }

    api(deps.appCompat)
    api(deps.bundles.coil)

    api(deps.bundles.compose)
    api(deps.koinCompose)
    debugApi(deps.uiToolingCompose)

    api(deps.bundles.lifecycle)
    api(deps.bundles.paging)
    api(deps.bundles.views)
    api(deps.ktxCore)
    api(deps.materialDesign)

    androidTestImplementation(deps.bundles.composeTest)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.ui"
