package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome

enum class AtsProvider {
    GREENHOUSE,
    LEVER,
    ASHBY;

    companion object {
        fun parse(value: String): Outcome<AtsProvider> = entries
            .firstOrNull { it.name.equals(value.trim(), ignoreCase = true) }
            ?.let { Outcome.Success(it) }
            ?: Outcome.Failure(CompanyError.UnknownAtsProvider(value))
    }
}