package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Result

@JvmInline
value class AtsToken private constructor(val value: String) {
    override fun toString(): String = value

    companion object {
        operator fun invoke(token: String): Result<AtsToken> {
            val trimmed = token.trim()
            return if (trimmed.isBlank()) Result.Failure(CompanyError.BlankAtsToken) else Result.Success(
                AtsToken(
                    trimmed
                )
            )
        }
    }
}