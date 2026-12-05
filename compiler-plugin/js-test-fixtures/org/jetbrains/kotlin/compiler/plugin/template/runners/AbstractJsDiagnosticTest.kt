package org.jetbrains.kotlin.compiler.plugin.template.runners

import org.jetbrains.kotlin.compiler.plugin.devkit.DISABLE_GENERATED_FIR_TAGS
import org.jetbrains.kotlin.compiler.plugin.devkit.runners.DevKitJsDiagnosticTest
import org.jetbrains.kotlin.compiler.plugin.template.services.configurePlugin
import org.jetbrains.kotlin.test.directives.FirDiagnosticsDirectives

open class AbstractJsDiagnosticTest : DevKitJsDiagnosticTest({
    configurePlugin()

    defaultDirectives {
        +FirDiagnosticsDirectives.FIR_DUMP
        +DISABLE_GENERATED_FIR_TAGS
    }
})
