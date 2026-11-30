package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome

@JvmInline
value class AtsToken private constructor(val value: String) {
    override fun toString(): String = value

    companion object {
        operator fun invoke(token: String): Outcome<AtsToken> {
            val trimmed = token.trim()
            return if (trimmed.isBlank()) Outcome.Failure(CompanyError.BlankAtsToken) else Outcome.Success(
                AtsToken(
                    trimmed
                )
            )
        }
    }
}