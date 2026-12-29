plugins {
    id("androidApplication")
    id("quality")
}

dependencies {
    debugImplementation(deps.leakCanary)
    implementation(projects.modules.common.di) { because("DI Module") }
    implementation(projects.modules.common.resources) { because("Resources Module") }
    implementation(projects.modules.features.profile) { because("Profile Module") }
    implementation(deps.bundles.coil)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.app"
