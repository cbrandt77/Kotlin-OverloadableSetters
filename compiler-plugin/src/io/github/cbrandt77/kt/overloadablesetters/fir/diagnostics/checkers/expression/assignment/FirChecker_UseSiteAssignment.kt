@file:Suppress("UnnecessaryOptInAnnotation")
@file:OptIn(DeprecatedForRemovalCompilerApi::class)
/*
 * Copyright (C) 2025 Caleb Brandt
 *
 * This file is part of Overloadable Setters.
 *
 * Overloadable Setters is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Overloadable Setters is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package io.github.cbrandt77.kt.overloadablesetters.fir.diagnostics.checkers.expression.assignment

import io.github.cbrandt77.kt.overloadablesetters.util.getPropertyNameFromSetterName
import org.jetbrains.kotlin.DeprecatedForRemovalCompilerApi
import org.jetbrains.kotlin.KtFakeSourceElementKind
import org.jetbrains.kotlin.diagnostics.DiagnosticReporter
import org.jetbrains.kotlin.fir.analysis.checkers.MppCheckerKind
import org.jetbrains.kotlin.fir.analysis.checkers.context.CheckerContext
import org.jetbrains.kotlin.fir.analysis.checkers.expression.FirExpressionChecker
import org.jetbrains.kotlin.fir.diagnostics.FirDiagnosticHolder
import org.jetbrains.kotlin.fir.expressions.FirFunctionCall
import org.jetbrains.kotlin.fir.expressions.FirStatement
import org.jetbrains.kotlin.fir.expressions.arguments
import org.jetbrains.kotlin.fir.references.isError
import org.jetbrains.kotlin.fir.resolve.diagnostics.ConeAmbiguityError
import org.jetbrains.kotlin.fir.resolve.diagnostics.ConeDiagnosticWithSingleCandidate
import org.jetbrains.kotlin.fir.resolve.diagnostics.ConeUnresolvedNameError

interface FirExpressionCheckerCompatMethods<E : FirStatement> {
	fun check(expression: E, context: CheckerContext, reporter: DiagnosticReporter)

	context(context: CheckerContext, reporter: DiagnosticReporter)
	fun check(expression: E)
}

abstract class FirExpressionCheckerCompat<E : FirStatement>(mppKind: MppCheckerKind) :
	FirExpressionChecker<E>(mppKind), FirExpressionCheckerCompatMethods<E> {
	override fun check(expression: E, context: CheckerContext, reporter: DiagnosticReporter) {
		context(context, reporter) { check(expression) }
	}

	// Hide the default implementation from 2.2.0-Beta2..<2.2.20, otherwise it could result in
	// infinite recursion
	context(context: CheckerContext, reporter: DiagnosticReporter)
	abstract override fun check(expression: E)
}

typealias FirFunctionCallCheckerCompat = FirExpressionCheckerCompat<FirFunctionCall>

//TODO do I even need this? it should link automatically, and just say "no function `set-bar` found"
object FirChecker_UseSiteAssignment : FirFunctionCallCheckerCompat(MppCheckerKind.Common) {
	context(ctx: CheckerContext, reporter: DiagnosticReporter)
	override fun check(expression: FirFunctionCall) {
		if (!expression.couldBeOverloadedSetterCall())
			return;
		
		val referencedPropertyName = expression.getErrorPropertyName()
		
		
	}
	
	private fun FirFunctionCall.couldBeOverloadedSetterCall(): Boolean {
		return source?.kind === KtFakeSourceElementKind.AssignmentPluginAltered && this.arguments.size == 1
	}
	
	private fun FirFunctionCall.getErrorPropertyName(): String? {
		if (!this.calleeReference.isError())
			return null;
		
		val calleeName = when (val diagnostic = (this.calleeReference as FirDiagnosticHolder).diagnostic) {
			is ConeAmbiguityError -> diagnostic.name
			is ConeDiagnosticWithSingleCandidate -> diagnostic.candidate.callInfo.name
			is ConeUnresolvedNameError -> diagnostic.name
			else -> calleeReference.name
		}
		
		return getPropertyNameFromSetterName(calleeName)
	}
}