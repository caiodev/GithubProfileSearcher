plugins {
    id("detekt")
    id("ktlint")
    id("kover")
}

dependencies {
    add("kover", project(":app"))
    add("kover", project(":modules:common:data"))
    add("kover", project(":modules:common:di"))
    add("kover", project(":modules:common:domain"))
    add("kover", project(":modules:common:resources"))
    add("kover", project(":modules:common:testing:instrumented"))
    add("kover", project(":modules:common:testing:jvm"))
    add("kover", project(":modules:common:testing:testing"))
    add("kover", project(":modules:common:ui"))
    add("kover", project(":modules:common:utils"))
    add("kover", project(":modules:features:profile"))
}

val moduleProjects: List<Project> = subprojects.filter { project -> project.buildFile.isFile }
val detektTasks: List<String> = moduleProjects.map { project -> "${project.path}:detekt" }
val ktlintTasks: List<String> = moduleProjects.map { project -> "${project.path}:ktlintFormat" }

moduleProjects.forEach { module ->
    module.tasks.matching { it.name == "ktlintFormat" }
        .configureEach { dependsOn(detektTasks) }
}

tasks.named("koverHtmlReport") {
    dependsOn(ktlintTasks)
}

tasks.register("qualityChecking") {
    description = "Runs all lint and test coverage tasks available."
    dependsOn("koverHtmlReport")
}
