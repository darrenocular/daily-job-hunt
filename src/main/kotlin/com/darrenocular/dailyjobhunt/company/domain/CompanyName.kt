package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Result

@JvmInline
value class CompanyName private constructor(val value: String) {
    override fun toString(): String = value

    companion object {
        operator fun invoke(value: String): Result<CompanyName> {
            val trimmed = value.trim()
            return if (trimmed.isBlank()) Result.Failure(CompanyError.BlankName) else Result.Success(CompanyName(trimmed))
        }
    }
}