package org.jetbrains.kotlin.compiler.plugin.template

import org.jetbrains.kotlin.compiler.plugin.devkit.DevKitTestGroup
import org.jetbrains.kotlin.compiler.plugin.template.runners.AbstractJsBoxTest
import org.jetbrains.kotlin.compiler.plugin.template.runners.AbstractJsDiagnosticTest
import org.jetbrains.kotlin.generators.util.TestGeneratorUtil

actual fun DevKitTestGroup.generateExtraTests() {
    testClass<AbstractJsDiagnosticTest> {
        model("diagnostics", excludedPattern = TestGeneratorUtil.KT_OR_KTS_WITH_FIR_PREFIX)
    }

    testClass<AbstractJsBoxTest> {
        model("box", excludedPattern = TestGeneratorUtil.KT_OR_KTS_WITH_FIR_PREFIX)
    }
}
