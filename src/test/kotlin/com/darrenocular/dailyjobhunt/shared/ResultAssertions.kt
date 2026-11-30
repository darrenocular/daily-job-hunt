package com.darrenocular.dailyjobhunt.shared

import io.kotest.matchers.shouldBe

fun <A> Result<A>.shouldBeOk(): A = when (this) {
    is Result.Success -> value
    is Result.Failure -> throw AssertionError("Expected Success but was Failure($error)")
}

fun Result<*>.shouldBeFailure(expected: DomainError): DomainError = when (this) {
    is Result.Success -> throw AssertionError("Expected Failure($expected) but was Success($value)")
    is Result.Failure -> error.shouldBe(expected)
}
