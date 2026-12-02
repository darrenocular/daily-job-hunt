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

    data class AtsBoardAlreadyRegistered(val atsBoard: AtsBoard) : CompanyError {
        override val message = "ATS board: '${atsBoard.provider}/${atsBoard.token}' is already registered"
    }

    data class InvalidCompanyId(val value: String) : CompanyError {
        override val message = "'$value' is not a valid company id"
    }

    data class CompanyNotFound(val id: CompanyId) : CompanyError {
        override val message = "No company with id ${id.value} found"
    }
}
