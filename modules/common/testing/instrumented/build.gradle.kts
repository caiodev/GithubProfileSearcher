plugins {
    id("androidLibrary")
    id("quality")
}

android {
    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.instrumented"
}

dependencies {
    api(projects.modules.common.testing.testing) { because("Common Testing Module") }
    api(deps.bundles.instrumentedTest)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.instrumented"
