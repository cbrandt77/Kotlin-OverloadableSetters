import org.jetbrains.kotlin.tooling.core.KotlinToolingVersion

plugins {
    id("devkit.compiler.plugin")
    id("module.publication")
}

val commonMainDir = file("src")

kotlin.sourceSets {
    commonMain {
        kotlin.setSrcDirs(listOf(commonMainDir))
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

    k2421GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsJs"))
    }

    k220GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsCliNonJs"))
    }

    k220_ij251_78GenerateTests {
        kotlin.setSrcDirs(listOf("generateTestsIde"))
    }
}

pluginDevKit {
    // JS box tests hardcode this path before 2.3.20
    createJsRepl { outputFile = rootDir.resolve("js/js.tests/testFixtures/org/jetbrains/kotlin/js/engine/repl.js") }
    versionHierarchy {
        split("2.3.20-dev-2702", "IsLocal")
        split("2.2.20-dev-7629", "FirValueParameterSymbol")
        val assignmentMismatchOnEquals = KotlinToolingVersion("2.3.20-dev-231")
        post(assignmentMismatchOnEquals, "assignmentMismatchOnEquals")
        pre(assignmentMismatchOnEquals, "assignmentMismatchOnRhs")

        split("2.2.20-dev-1622", "RegisterDiagnosticContainer")
    }

    componentRegistrar = "io.github.cbrandt77.kt.overloadablesetters.CompilerPluginRegistrar_OverloadableSetters"
    commandLineProcessor = "io.github.cbrandt77.kt.overloadablesetters.SimpleCommandLineProcessor"

    generateTestsClass = "org.jetbrains.kotlin.compiler.plugin.template.GenerateTestsKt"
    testDataLibraries { common("$group:plugin-annotations:$version") }
}

// Will be unnecessary once https://github.com/Kotlin/compiler-plugin-dev-kit/issues/50 is implemented
kotlin.sourceSets {
    configureEach {
        if (this == commonMain.get()) return@configureEach
        if (this == commonTest.get()) return@configureEach
        if (kotlin.srcDirs.any { it.startsWith(commonMainDir) }) kotlin.setSrcDirs(listOf(name))
        if (name.endsWith("Test")) resources.setSrcDirs(listOf("${name}Data"))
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

buildConfig {
    packageName(project.group.toString())
    
    className = "OverloadableSettersBuildConfig"

    buildConfigField("String", "OPT_USECAMELCASE_CLINAME", "\"camelcase\"")
    buildConfigField("String", "OPT_SETTERPATTERN_CLINAME", "\"setter-pattern\"")
}
