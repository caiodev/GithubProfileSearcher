plugins {
    id("org.jetbrains.kotlin.jvm")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
