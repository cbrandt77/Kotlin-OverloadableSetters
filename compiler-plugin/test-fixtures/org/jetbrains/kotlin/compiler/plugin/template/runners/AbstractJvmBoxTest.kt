package org.jetbrains.kotlin.compiler.plugin.template.runners

import org.jetbrains.kotlin.compiler.plugin.devkit.runners.BackportedFirBlackBoxCodegenTestSpecBase
import org.jetbrains.kotlin.compiler.plugin.template.services.configurePlugin
import org.jetbrains.kotlin.test.directives.CodegenTestDirectives
import org.jetbrains.kotlin.test.directives.JvmEnvironmentConfigurationDirectives

open class AbstractJvmBoxTest : BackportedFirBlackBoxCodegenTestSpecBase({
    /*
     * Containers of different directives, which can be used in tests:
     * - ModuleStructureDirectives
     * - LanguageSettingsDirectives
     * - DiagnosticsDirectives
     * - FirDiagnosticsDirectives
     * - CodegenTestDirectives
     * - JvmEnvironmentConfigurationDirectives
     *
     * All of them are located in `org.jetbrains.kotlin.test.directives` package
     */
    defaultDirectives {
//            +CodegenTestDirectives.DUMP_IR
//            +FirDiagnosticsDirectives.FIR_DUMP
        +JvmEnvironmentConfigurationDirectives.FULL_JDK

        +CodegenTestDirectives.IGNORE_DEXING // Avoids loading R8 from the classpath.
    }

    configurePlugin()
})
