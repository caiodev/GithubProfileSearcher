plugins {
    `kotlin-dsl`
}

repositories {
    mavenCentral()
    google()
    gradlePluginPortal()
}

dependencies {
    implementation("com.android.tools.build:gradle:${deps.versions.agp.get()}")
    implementation("com.google.devtools.ksp:symbol-processing-gradle-plugin:${deps.versions.ksp.get()}")
    implementation("org.jetbrains.kotlin:compose-compiler-gradle-plugin:${deps.versions.kotlin.get()}")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:${deps.versions.kotlin.get()}")
    implementation("org.jetbrains.kotlin:kotlin-serialization:${deps.versions.kotlin.get()}")
    implementation("org.jetbrains.kotlinx:kover-gradle-plugin:${deps.versions.kover.get()}")
    implementation("dev.detekt:detekt-gradle-plugin:${deps.versions.detekt.get()}")
    implementation("org.jlleitschuh.gradle:ktlint-gradle:${deps.versions.ktlintPlugin.get()}")
}

kotlin {
    jvmToolchain(
        jdkVersion = deps.versions.jvm
            .get()
            .toInt(),
    )
}
