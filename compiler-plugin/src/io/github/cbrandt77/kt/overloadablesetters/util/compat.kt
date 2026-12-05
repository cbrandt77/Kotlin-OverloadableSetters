package io.github.cbrandt77.kt.overloadablesetters.util

import org.jetbrains.kotlin.fir.symbols.impl.FirValueParameterSymbol
import org.jetbrains.kotlin.name.Name

expect fun firValueParameterSymbol(name: Name): FirValueParameterSymbol
