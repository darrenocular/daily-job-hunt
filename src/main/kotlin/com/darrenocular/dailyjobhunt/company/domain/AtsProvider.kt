package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Result

enum class AtsProvider {
    GREENHOUSE,
    LEVER,
    ASHBY;

    companion object {
        fun parse(value: String): Result<AtsProvider> = entries
            .firstOrNull { it.name.equals(value.trim(), ignoreCase = true) }
            ?.let { Result.Success(it) }
            ?: Result.Failure(CompanyError.UnknownAtsProvider(value))
    }
}