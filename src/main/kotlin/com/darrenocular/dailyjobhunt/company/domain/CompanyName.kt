package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome

@JvmInline
value class CompanyName private constructor(val value: String) {
    override fun toString(): String = value

    companion object {
        operator fun invoke(value: String): Outcome<CompanyName> {
            val trimmed = value.trim()
            return if (trimmed.isBlank()) Outcome.Failure(CompanyError.BlankName) else Outcome.Success(
                CompanyName(
                    trimmed
                )
            )
        }
    }
}