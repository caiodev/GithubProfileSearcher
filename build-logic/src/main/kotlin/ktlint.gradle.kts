import org.jlleitschuh.gradle.ktlint.reporter.ReporterType

plugins {
    id("org.jlleitschuh.gradle.ktlint")
}

configurations.configureEach {
    if (name == "ktlint" || name == "ktlintRuleset") {
        attributes {
            attribute(
                TargetJvmEnvironment.TARGET_JVM_ENVIRONMENT_ATTRIBUTE,
                objects.named(
                    TargetJvmEnvironment::class.java,
                    TargetJvmEnvironment.STANDARD_JVM
                )
            )
        }
    }
}

val depsCatalog = extensions
    .getByType<VersionCatalogsExtension>()
    .named("deps")

ktlint {
    android = true
    debug = true
    enableExperimentalRules = true
    outputColorName = "RED"
    outputToConsole = true
    verbose = true
    version = depsCatalog.findVersion("ktlint").get().requiredVersion

    filter {
        exclude("**/generated/**")
        include("**/kotlin/**")
    }

    reporters {
        reporter(ReporterType.HTML)
    }
}
