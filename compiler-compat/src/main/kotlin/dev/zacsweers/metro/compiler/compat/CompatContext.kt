// Copyright (C) 2025 Zac Sweers
// SPDX-License-Identifier: Apache-2.0
package dev.zacsweers.metro.compiler.compat

import org.jetbrains.kotlin.KtFakeSourceElementKind
import org.jetbrains.kotlin.KtSourceElement
import org.jetbrains.kotlin.KtSourceElementOffsetStrategy
import org.jetbrains.kotlin.compiler.plugin.devkit.fakeElementCompat
import org.jetbrains.kotlin.fir.resolve.getContainingClassSymbol as getContainingClassSymbolNative
import org.jetbrains.kotlin.fir.symbols.FirBasedSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirClassLikeSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirValueParameterSymbol
import org.jetbrains.kotlin.name.Name

expect fun firValueParameterSymbol(name: Name): FirValueParameterSymbol

interface CompatContext {
	companion object : CompatContext
	/**
	 * Returns the ClassLikeDeclaration where the Fir object has been defined or null if no proper
	 * declaration has been found. The containing symbol is resolved using the declaration-site
	 * session. For example:
	 * ```kotlin
	 * expect class MyClass {
	 *     fun test() // (1)
	 * }
	 *
	 * actual class MyClass {
	 *     actual fun test() {} // (2)
	 * }
	 * ```
	 *
	 * Calling [getContainingClassSymbol] for the symbol of `(1)` will return `expect class MyClass`,
	 * but calling it for `(2)` will give `actual class MyClass`.
	 */
	@CompatApi(since = "2.3.0", reason = CompatApi.Reason.DELETED)
	fun FirBasedSymbol<*>.getContainingClassSymbol(): FirClassLikeSymbol<*>? = getContainingClassSymbolNative()

	// Changed to a new KtSourceElementOffsetStrategy overload in Kotlin 2.3.0
	fun KtSourceElement.fakeElement(
		newKind: KtFakeSourceElementKind,
		startOffset: Int = -1,
		endOffset: Int = -1,
	): KtSourceElement = fakeElementCompat(newKind, KtSourceElementOffsetStrategy.Custom.Initialized(startOffset, endOffset))

	@CompatApi(
			since = "2.2.20-ij252-24",
			reason = CompatApi.Reason.ABI_CHANGE,
			message = "In this specific version, they remove the default constructor and add a 'name' parameter."
	)
	fun newFirValueParameterSymbol(name: Name): FirValueParameterSymbol = firValueParameterSymbol(name)
}

@Suppress("UNUSED")
internal annotation class CompatApi(
	val since: String,
	val reason: Reason,
	val message: String = "",
) {
	enum class Reason {
		DELETED,
		RENAMED,
		ABI_CHANGE,
		COMPAT,
	}
}
