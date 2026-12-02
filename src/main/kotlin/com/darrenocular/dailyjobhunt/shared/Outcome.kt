package com.darrenocular.dailyjobhunt.shared

sealed interface Outcome<out A> {
    data class Success<out A>(val value: A) : Outcome<A>
    data class Failure(val error: DomainError) : Outcome<Nothing>
}

// Unwraps value in Success, transform via f(), and wraps return value in Success again.
// Else, returns Failure with error.
inline fun <A, B> Outcome<A>.map(f: (A) -> B): Outcome<B> = when (this) {
    is Outcome.Success -> Outcome.Success(f(value))
    is Outcome.Failure -> this
}

// Same as `map` but for f() that returns an Outcome.
inline fun <A, B> Outcome<A>.flatMap(f: (A) -> Outcome<B>): Outcome<B> = when (this) {
    is Outcome.Success -> f(value)
    is Outcome.Failure -> this
}

// Unwraps value in Outcome, handles it depending on its state.
inline fun <A, B> Outcome<A>.fold(onSuccess: (A) -> B, onFailure: (DomainError) -> B): B =
    when (this) {
        is Outcome.Success -> onSuccess(value)
        is Outcome.Failure -> onFailure(error)
    }

// Unwraps Success, or lets caller return early with onFailure.
inline fun <A> Outcome<A>.getOrElse(onFailure: (DomainError) -> Nothing): A = when (this) {
    is Outcome.Success -> value
    is Outcome.Failure -> onFailure(error)
}

// Unwraps Success, or throws an error for corrupt data from DB.
fun <A> Outcome<A>.getOrThrowCorrupt(context: String): A = when (this) {
    is Outcome.Success -> value
    is Outcome.Failure -> throw IllegalStateException("Corrupt data in $context: ${error.message}")
}