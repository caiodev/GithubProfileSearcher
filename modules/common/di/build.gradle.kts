plugins {
    id("androidLibrary")
    id("quality")
}

android {
    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.di"
}

dependencies {
    api(deps.bundles.koin)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.di"
