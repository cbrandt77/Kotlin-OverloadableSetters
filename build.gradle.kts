plugins {
    id("root.publication")
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.build.config)
    alias(libs.plugins.gradle.plugin.publish) apply false
    alias(libs.plugins.binary.compatibility.validator) apply false
}

allprojects {
    group = "io.github.cbrandt77.kt.overloadablesetters"
    version = "1.0.0"
}

tasks.named("publishToMavenLocal") {
    arrayOf(project(":compiler-plugin"), project(":gradle-plugin")).forEach {
        dependsOn(it.tasks["publishToMavenLocal"])
    }
    dependsOn(gradle.includedBuild("plugin-annotations").task(":publishToMavenLocal"))
    group = "custom"

}


tasks.register("publishForRelease") {
    group = "custom"
    dependsOn(project(":gradle-plugin").tasks["publishPlugins"])
    arrayOf(project(":compiler-plugin")).forEach {
        dependsOn(it.tasks["publishAndReleaseToMavenCentral"])
    }
    dependsOn(gradle.includedBuild("plugin-annotations").task(":publishAndReleaseToMavenCentral"))

}