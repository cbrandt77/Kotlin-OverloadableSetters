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

    jsTestFixtures {
        kotlin.setSrcDirs(listOf("js-test-fixtures"))
    }

    commonTest {
        kotlin.setSrcDirs(listOf("test"))
        resources.setSrcDirs(listOf("testData"))
    }

    generateTests {
        kotlin.setSrcDirs(listOf("generateTests"))
    }

    k230GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsJs"))
    }

    k2220GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsCliNonJs"))
    }

    k2220_dev_5812GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsIde"))
    }
}

pluginDevKit {
    // JS box tests hardcode this path before 2.3.20
    createJsRepl { outputFile = rootDir.resolve("js/js.tests/testFixtures/org/jetbrains/kotlin/js/engine/repl.js") }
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
