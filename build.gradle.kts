plugins {
    id("quality")
}

tasks.register<Delete>("clean") {
    description = "Removes /build directories from all projects."
    group = "build"
    delete(allprojects.map { project -> project.layout.buildDirectory })
    dependsOn(gradle.includedBuilds.map { includedBuild -> includedBuild.task(":clean") })
}
