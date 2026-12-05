package org.jetbrains.kotlin.compiler.plugin.template.runners

import org.jetbrains.kotlin.compiler.plugin.devkit.DISABLE_GENERATED_FIR_TAGS
import org.jetbrains.kotlin.compiler.plugin.devkit.runners.BackportedFirPhasedDiagnosticTest
import org.jetbrains.kotlin.compiler.plugin.template.services.configurePlugin
import org.jetbrains.kotlin.test.directives.CodegenTestDirectives
import org.jetbrains.kotlin.test.directives.FirDiagnosticsDirectives
import org.jetbrains.kotlin.test.directives.JvmEnvironmentConfigurationDirectives

open class AbstractJvmDiagnosticTest : BackportedFirPhasedDiagnosticTest({
    /*
     * Containers of different directives, which can be used in tests:
     * - ModuleStructureDirectives
     * - LanguageSettingsDirectives
     * - DiagnosticsDirectives
     * - FirDiagnosticsDirectives
     *
     * All of them are located in `org.jetbrains.kotlin.test.directives` package
     */
    defaultDirectives {
        +FirDiagnosticsDirectives.FIR_DUMP
        +DISABLE_GENERATED_FIR_TAGS
        +JvmEnvironmentConfigurationDirectives.FULL_JDK

        +CodegenTestDirectives.IGNORE_DEXING // Avoids loading R8 from the classpath.
    }

    configurePlugin()
})