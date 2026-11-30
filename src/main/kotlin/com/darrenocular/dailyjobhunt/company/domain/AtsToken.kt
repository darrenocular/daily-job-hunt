package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome

@JvmInline
value class AtsToken private constructor(val value: String) {
    override fun toString(): String = value

    companion object {
        operator fun invoke(token: String): Outcome<AtsToken> {
            val normalized = token.trim().lowercase()
            return if (normalized.isBlank()) Outcome.Failure(CompanyError.BlankAtsToken) else Outcome.Success(
                AtsToken(
                    normalized
                )
            )
        }
    }
}