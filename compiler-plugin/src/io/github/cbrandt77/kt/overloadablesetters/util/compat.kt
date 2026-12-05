package io.github.cbrandt77.kt.overloadablesetters.util

import org.jetbrains.kotlin.diagnostics.KtDiagnosticsContainer
import org.jetbrains.kotlin.fir.declarations.FirProperty
import org.jetbrains.kotlin.fir.declarations.builder.FirNamedFunctionBuilder
import org.jetbrains.kotlin.fir.declarations.impl.FirDefaultPropertyGetter
import org.jetbrains.kotlin.fir.extensions.FirExtensionRegistrar
import org.jetbrains.kotlin.fir.symbols.SymbolInternals
import org.jetbrains.kotlin.fir.symbols.impl.FirPropertySymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirValueParameterSymbol
import org.jetbrains.kotlin.name.Name

expect fun firValueParameterSymbol(name: Name): FirValueParameterSymbol

val FirProperty.canNarrowDownGetterType: Boolean
    get() = backingField != null && getter is FirDefaultPropertyGetter

@OptIn(SymbolInternals::class)
val FirPropertySymbol.canNarrowDownGetterType: Boolean
    get() = fir.canNarrowDownGetterType

expect var FirNamedFunctionBuilder.isLocalCompat: Boolean

expect abstract class FirExtensionRegistrarCompat(): FirExtensionRegistrar {
    protected fun ExtensionRegistrarContext.registerDiagnosticContainersCompat(vararg diagnosticContainers: KtDiagnosticsContainer)
}
