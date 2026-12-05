package io.github.cbrandt77.kt.overloadablesetters.util

import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrar

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual abstract class FirExtensionRegistrarCompat actual constructor() :
    FirExtensionRegistrar() {
    protected actual fun ExtensionRegistrarContext.registerDiagnosticContainersCompat(
        vararg diagnosticContainers: KtDiagnosticsContainer
    ) = registerDiagnosticContainers(*diagnosticContainers)
}
