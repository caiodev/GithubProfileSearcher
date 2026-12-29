plugins {
    id("com.android.library")
    id("com.google.devtools.ksp")
    id("org.jetbrains.kotlin.plugin.serialization")
}

val depsCatalog = extensions.getByType<VersionCatalogsExtension>().named("deps")

android {
    defaultConfig {
        compileSdk {
            version = release(
                depsCatalog.findVersion("compileSdk").get().requiredVersion.toInt(),
            ) {
                minorApiLevel = depsCatalog.findVersion("minorAPILevel").get().requiredVersion.toInt()
            }
        }
        minSdk =
            depsCatalog.findVersion("minSdk").get().requiredVersion.toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    ksp {
        arg("room.schemaLocation", "$projectDir/schemas")
    }

    packaging {
        resources {
            excludes += setOf(
                "/META-INF/{AL2.0,LGPL2.1,LICENSE.md,LICENSE-notice.md,licenses/ASM}",
                "win32-x86{/attach_hotspot_windows.dll,-64/attach_hotspot_windows.dll}",
                "kotlin{/annotation/annotation,/collections/collections,/coroutines/coroutines," + "/internal/internal,/kotlin,/ranges/ranges,/reflect/reflect}.kotlin_builtins",
            )
        }
    }
}

kotlin {
    jvmToolchain(
        jdkVersion =
            depsCatalog.findVersion("jvm").get().requiredVersion.toInt(),
    )
}

tasks.withType<Test> {
    systemProperty("includeAndroidResources", "true")
    useJUnitPlatform()
}
