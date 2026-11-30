package com.darrenocular.dailyjobhunt.shared

sealed interface Result<out A> {
    data class Success<out A>(val value: A) : Result<A>
    data class Failure(val error: DomainError) : Result<Nothing>
}

// Unwraps value in Success, transform via f(), and wraps return value in Success again.
// Else, returns Failure with error.
inline fun <A, B> Result<A>.map(f: (A) -> B): Result<B> = when (this) {
    is Result.Success -> Result.Success(f(value))
    is Result.Failure -> this
}

// Same as `map` but for f() that returns a Result.
inline fun <A, B> Result<A>.flatMap(f: (A) -> Result<B>): Result<B> = when (this) {
    is Result.Success -> f(value)
    is Result.Failure -> this
}

// Unwraps value in Result, handles it depending on its state.
inline fun <A, B> Result<A>.fold(onSuccess: (A) -> B, onFailure: (DomainError) -> B): B =
    when (this) {
        is Result.Success -> onSuccess(value)
        is Result.Failure -> onFailure(error)
    }