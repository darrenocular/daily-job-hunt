package com.darrenocular.dailyjobhunt.company.infrastructure.persistence.mapper

import com.darrenocular.dailyjobhunt.company.domain.AtsBoard
import com.darrenocular.dailyjobhunt.company.domain.Company
import com.darrenocular.dailyjobhunt.company.domain.CompanyId
import com.darrenocular.dailyjobhunt.company.domain.CompanyName
import com.darrenocular.dailyjobhunt.company.infrastructure.persistence.entity.CompanyEntity
import com.darrenocular.dailyjobhunt.shared.getOrThrowCorrupt

internal object CompanyMapper {
    fun CompanyEntity.toCompanyDomain() = Company.rehydrate(
        id = CompanyId(id),
        name = CompanyName.parse(name).getOrThrowCorrupt("Company.name"),
        atsBoard = AtsBoard.parse(
            provider = atsProvider,
            token = atsToken,
        ).getOrThrowCorrupt("Company.atsBoard")
    )

    fun Company.toCompanyEntity() = CompanyEntity(
        id = id.value,
        name = name.value,
        atsProvider = atsBoard.provider.name,
        atsToken = atsBoard.token.value,
    )
}