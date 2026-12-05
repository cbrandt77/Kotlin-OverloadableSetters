plugins {
    id("kotlin-jvm-convention")
    id("devkit.gradle.plugin")
}

sourceSets {
    main {
        java.setSrcDirs(listOf("src"))
        resources.setSrcDirs(listOf("resources"))
    }
    test {
        java.setSrcDirs(listOf("test"))
        resources.setSrcDirs(listOf("testResources"))
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xskip-metadata-version-check") // TODO remove after updating Kotlin version
    }
}

dependencies {
    implementation(kotlin("gradle-plugin-api"))
    
    testImplementation(kotlin("test-junit5"))
}

buildConfig {
    packageName(project.group.toString())
    
    className = "OverloadableSettersBuildConfig"
    
    buildConfigField("String", "OPT_USECAMELCASE_CLINAME", "\"camelcase\"")
    buildConfigField("String", "OPT_SETTERPATTERN_CLINAME", "\"setter-pattern\"")
}

pluginDevKit {
    compilerPlugin(project(":compiler-plugin"))
    companionLibrary(project(":plugin-annotations"))
}

gradlePlugin {
    vcsUrl = "https://github.com/cbrandt77/Kotlin-OverloadableSetters.git"
    website = "https://github.com/cbrandt77/Kotlin-OverloadableSetters"
    
    plugins {
        create("OverloadableSettersPlugin") {
            id = "io.github.cbrandt77.kt.overloadablesetters"
            displayName = "OverloadableSettersPlugin"
            description = "Add custom setters for your Kotlin properties with different types, like setting a String field with an Int or a Char."
            implementationClass = "io.github.cbrandt77.kt.overloadablesetters.gradle.OverloadableSettersGradlePlugin"
            tags = listOf("kotlin", "kotlin-compiler-plugin")
        }
    }
}
