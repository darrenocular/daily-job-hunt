package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.DomainError

sealed interface CompanyError : DomainError {
    data object BlankName : CompanyError {
        override val message = "Company name must not be blank"
    }

    data object BlankAtsToken : CompanyError {
        override val message = "ATS token must not be blank"
    }

    data class UnknownAtsProvider(val atsProvider: String) : CompanyError {
        override val message =
            "Unknown ATS provider: $atsProvider. Supported: ${AtsProvider.entries.joinToString { it.name }}"
    }
}