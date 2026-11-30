package com.darrenocular.dailyjobhunt.shared

import io.kotest.matchers.shouldBe

fun <A> Outcome<A>.shouldBeOk(): A = when (this) {
    is Outcome.Success -> value
    is Outcome.Failure -> throw AssertionError("Expected Success but was Failure($error)")
}

fun Outcome<*>.shouldBeFailure(expected: DomainError): DomainError = when (this) {
    is Outcome.Success -> throw AssertionError("Expected Failure($expected) but was Success($value)")
    is Outcome.Failure -> error.shouldBe(expected)
}
