plugins {
    id("devkit.compiler.plugin")
    id("module.publication")
}

kotlin.sourceSets {
    commonMain {
        kotlin.setSrcDirs(listOf("src"))
    }

    commonTestFixtures {
        kotlin.setSrcDirs(listOf("test-fixtures"))
    }

    commonTest {
        kotlin.setSrcDirs(listOf("test"))
        resources.setSrcDirs(listOf("testData"))
    }

    generateTests {
        kotlin.setSrcDirs(listOf("generateTests"))
    }
}

pluginDevKit {
    versionHierarchy {
        split("2.2.20-dev-7629", "FirValueParameterSymbol")
    }

    componentRegistrar = "io.github.cbrandt77.kt.overloadablesetters.CompilerPluginRegistrar_OverloadableSetters"
    commandLineProcessor = "io.github.cbrandt77.kt.overloadablesetters.SimpleCommandLineProcessor"

    generateTestsClass = "org.jetbrains.kotlin.compiler.plugin.template.GenerateTestsKt"
    testDataLibraries { common("$group:plugin-annotations:$version") }
}

kotlin.sourceSets {
    named("preFirValueParameterSymbolMain") {
        kotlin.setSrcDirs(listOf("preFirValueParameterSymbolMain"))
    }
    named("postFirValueParameterSymbolMain") {
        kotlin.setSrcDirs(listOf("postFirValueParameterSymbolMain"))
    }
}

buildConfig {
    useKotlinOutput {
        internalVisibility = true
    }
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xcontext-parameters")
        freeCompilerArgs.add("-Xskip-metadata-version-check") // TODO remove after updating Kotlin version
    }
}

buildConfig {
    packageName(project.group.toString())
    
    className = "OverloadableSettersBuildConfig"

    buildConfigField("String", "OPT_USECAMELCASE_CLINAME", "\"camelcase\"")
    buildConfigField("String", "OPT_SETTERPATTERN_CLINAME", "\"setter-pattern\"")
}
