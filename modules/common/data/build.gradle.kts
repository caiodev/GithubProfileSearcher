plugins {
    id("androidLibraryKspSerialization")
    id("quality")
}

android {

    buildFeatures {
        buildConfig = true
    }

    flavorDimensions.add("version")

    productFlavors {
        create("demo") {
            dimension = "version"
            buildConfigField("String", "BASE_URL", "\"https://api.github.com/\"")
        }

        create("full") {
            dimension = "version"
            buildConfigField("String", "BASE_URL", "\"https://api.github.com/\"")
        }
    }

    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.data"
}

dependencies {
    implementation(projects.modules.common.di) { because("DI Module") }
    implementation(projects.modules.common.domain) { because("Domain Module") }
    implementation(projects.modules.common.resources) { because("Resources Module") }
    implementation(projects.modules.common.utils) { because("Utils Module") }
    androidTestImplementation(projects.modules.common.testing.instrumented) { because("Android Testing Module") }
    testImplementation(projects.modules.common.testing.jvm) { because("JVM Testing Module") }

    implementation(deps.bundles.apiConnection)

    debugImplementation(deps.debugChucker)
    releaseImplementation(deps.releaseChucker)

    implementation(deps.room)
    ksp(deps.roomCompiler)

    implementation(deps.bundles.workManager)

    androidTestImplementation(deps.workManagerTest)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.data"
