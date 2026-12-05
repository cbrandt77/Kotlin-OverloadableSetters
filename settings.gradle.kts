pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
    
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositories {
        mavenCentral()
        google()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
    kotlin("compiler.plugin.devkit") version "0.2.0"
}

rootProject.name = "OverloadableSetters"

include("compiler-plugin")
include("gradle-plugin")
include("plugin-annotations")
include("compiler-compat")
includeBuild("test-project")
