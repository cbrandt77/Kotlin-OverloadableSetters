pluginManagement {
	includeBuild("../publication-logic")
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

	versionCatalogs {
		create("libs") {
			from(files("../gradle/libs.versions.toml"))
		}
	}
}
