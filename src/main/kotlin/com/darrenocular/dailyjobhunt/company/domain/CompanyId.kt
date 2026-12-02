package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome
import com.darrenocular.dailyjobhunt.shared.toUuidOrNull
import java.util.UUID

@JvmInline
value class CompanyId(val value: UUID) {
    companion object {
        fun generate(): CompanyId = CompanyId(UUID.randomUUID())

        fun parse(value: String): Outcome<CompanyId> = value.toUuidOrNull()
            ?.let { Outcome.Success(CompanyId(it)) }
            ?: Outcome.Failure(CompanyError.InvalidCompanyId(value))
    }
}
