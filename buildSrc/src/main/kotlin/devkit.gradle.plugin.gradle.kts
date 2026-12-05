import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
	kotlin("compiler.plugin.devkit.gradle-plugin")
}

pluginDevKit {
	configure()
}
