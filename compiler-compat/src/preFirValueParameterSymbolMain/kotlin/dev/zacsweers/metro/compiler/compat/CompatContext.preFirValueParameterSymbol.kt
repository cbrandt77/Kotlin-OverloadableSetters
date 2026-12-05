package dev.zacsweers.metro.compiler.compat

import org.jetbrains.kotlin.fir.symbols.impl.FirValueParameterSymbol
import org.jetbrains.kotlin.name.Name

actual fun firValueParameterSymbol(name: Name): FirValueParameterSymbol = FirValueParameterSymbol(name)
