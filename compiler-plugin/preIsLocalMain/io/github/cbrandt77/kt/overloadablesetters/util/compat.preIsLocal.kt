package io.github.cbrandt77.kt.overloadablesetters.util

import org.jetbrains.kotlin.fir.declarations.builder.FirNamedFunctionBuilder

actual var FirNamedFunctionBuilder.isLocalCompat: Boolean
    get() = false
    set(value) {}
