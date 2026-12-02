package com.darrenocular.dailyjobhunt.company.infrastructure.persistence.entity

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table
import java.util.UUID

@Table("company")
data class CompanyEntity(
    @Id val id: UUID,
    val name: String,
    val atsProvider: String,
    val atsToken: String,
)
