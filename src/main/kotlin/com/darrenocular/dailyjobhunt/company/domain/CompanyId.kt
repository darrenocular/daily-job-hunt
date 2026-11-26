package com.darrenocular.dailyjobhunt.company.domain

import java.util.*

@JvmInline
value class CompanyId(val value: UUID) {
    companion object {
        fun generate(): CompanyId = CompanyId(UUID.randomUUID())
        fun fromString(str: String): CompanyId = CompanyId(UUID.fromString(str))
    }
}