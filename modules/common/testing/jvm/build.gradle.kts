plugins {
    id("kotlinJvm")
    id("quality")
}

dependencies {
    api(projects.modules.common.testing.testing) { because("Common Testing") }
    api(deps.bundles.jvmTest)
    runtimeOnly(deps.junit5Engine)
    runtimeOnly(deps.junit5PlatformLauncher)
}

group = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.jvm"
