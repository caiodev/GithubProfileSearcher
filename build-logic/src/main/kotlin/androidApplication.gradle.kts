plugins {
    id("com.android.application")
}

val depsCatalog = extensions
    .getByType<VersionCatalogsExtension>()
    .named("deps")

android {
    defaultConfig {
        applicationId = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.app"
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
        targetSdk =
            depsCatalog.findVersion("compileSdk").get().requiredVersion.toInt()
        versionCode =
            depsCatalog.findVersion("versionCode").get().requiredVersion.toInt()
        versionName =
            depsCatalog.findVersion("versionName").get().requiredVersion
        vectorDrawables.useSupportLibrary = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            isMinifyEnabled = false
            isShrinkResources = false
            signingConfig = signingConfigs.getByName("debug")
        }

        release {
            applicationIdSuffix = ".release"
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    flavorDimensions += "version"

    productFlavors {
        create("demo") {
            dimension = "version"
        }
        create("full") {
            dimension = "version"
        }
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

    namespace = "githubprofilesearcher.caiodev.com.br.githubprofilesearcher.app"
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
