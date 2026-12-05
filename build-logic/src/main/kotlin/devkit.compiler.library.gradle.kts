import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("compiler.plugin.devkit.compiler-library")
}

java { toolchain.languageVersion = JavaLanguageVersion.of(JAVA_VERSION) }

pluginDevKit {
    configure()
    testAgainst.configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.fromTarget(JAVA_VERSION.toString()))
        }
    }
}
