import gradle.kotlin.dsl.accessors._de3f862e792f5cf1041e444cd8032198.kotlin

plugins {
    id("com.android.library")
}

val depsCatalog = extensions
    .getByType<VersionCatalogsExtension>()
    .named("deps")

android {
    defaultConfig {
        compileSdk {
            version =
                release(
                    version = depsCatalog.findVersion("compileSdk").get().requiredVersion.toInt(),
                ) {
                    minorApiLevel =
                        depsCatalog.findVersion("minorAPILevel").get().requiredVersion.toInt()
                }
        }
        minSdk =
            depsCatalog.findVersion("minSdk").get().requiredVersion.toInt()
    }

    packaging {
        resources {
            excludes +=
                setOf(
                    "/META-INF/{AL2.0,LGPL2.1,LICENSE.md,LICENSE-notice.md,licenses/ASM}",
                    "win32-x86{/attach_hotspot_windows.dll,-64/attach_hotspot_windows.dll}",
                    "kotlin{/annotation/annotation,/collections/collections,/coroutines/coroutines," +
                            "/internal/internal,/kotlin,/ranges/ranges,/reflect/reflect}.kotlin_builtins",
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
