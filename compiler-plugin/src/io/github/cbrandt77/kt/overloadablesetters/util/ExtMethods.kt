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

package io.github.cbrandt77.kt.overloadablesetters.util

import org.jetbrains.kotlin.fir.FirSession
import org.jetbrains.kotlin.fir.declarations.FirFunction
import org.jetbrains.kotlin.fir.declarations.FirResolvePhase
import org.jetbrains.kotlin.fir.declarations.utils.isExtension
import org.jetbrains.kotlin.fir.resolve.getContainingClass
import org.jetbrains.kotlin.fir.resolve.getSuperTypes
import org.jetbrains.kotlin.fir.resolve.toClassSymbol
import org.jetbrains.kotlin.fir.resolve.toRegularClassSymbol
import org.jetbrains.kotlin.fir.scopes.impl.declaredMemberScope
import org.jetbrains.kotlin.fir.scopes.processAllCallables
import org.jetbrains.kotlin.fir.symbols.impl.FirCallableSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirClassSymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirPropertySymbol
import org.jetbrains.kotlin.fir.symbols.impl.FirRegularClassSymbol
import org.jetbrains.kotlin.fir.types.coneType
import org.jetbrains.kotlin.name.Name

/**
 * Process all callables (including functions, enum entries and properties, excluding constructors) declared directly in a given class.
 *
 * This function processed only declared callables, including generated callables, but excluding constructors.
 * Inherited callables are not processed.
 *
 * @param session given use-site session
 * @param memberRequiredPhase the required phase for processed members, status phase is the default one
 */
fun FirClassSymbol<*>.processAllDeclaredCallables(
	session: FirSession,
	memberRequiredPhase: FirResolvePhase = FirResolvePhase.STATUS,
	processor: (FirCallableSymbol<*>) -> Unit
) {
	session.declaredMemberScope(this, memberRequiredPhase).processAllCallables(processor)
}

fun FirClassSymbol<*>.getDeclaredAndInheritedCallables(session: FirSession, memberRequiredPhase: FirResolvePhase = FirResolvePhase.STATUS): Sequence<FirCallableSymbol<*>> {
	val superTypeSequence = this.getSuperTypes(session)
		.asSequence()
		.mapNotNull { it.toClassSymbol(session) }
	
	return (sequenceOf(this) + superTypeSequence)
		.flatMap { classSymbol ->
			mutableListOf<FirCallableSymbol<*>>().apply {
				classSymbol.processAllDeclaredCallables(session, memberRequiredPhase, processor=this::add)
			}// possible stdlib addition: sequence flat-mapping with callback support?
		}
}

fun FirFunction.getReceiverClass(session: FirSession): FirRegularClassSymbol? {
	return when {
		this.isExtension -> this.receiverParameter?.typeRef?.coneType?.toRegularClassSymbol(session)
		else -> this.getContainingClass()?.symbol
	}
}

fun findPropertyByName(owningClass: FirClassSymbol<*>, propertyName: String, session: FirSession): Sequence<FirPropertySymbol> {
	val name = Name.identifier(propertyName)
	return owningClass.propertiesInScope(session).filter { it.name == name }
}

// TODO turn this into a scope search instead of a direct "check the class", both so we get the extension properties AND the supertype properties
fun FirClassSymbol<*>.propertiesInScope(session: FirSession, memberRequiredPhase: FirResolvePhase = FirResolvePhase.STATUS): Sequence<FirPropertySymbol> {
	return this.getDeclaredAndInheritedCallables(session, memberRequiredPhase)
		.filterIsInstance<FirPropertySymbol>()
}
