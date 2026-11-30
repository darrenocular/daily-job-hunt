package com.darrenocular.dailyjobhunt.company.domain

interface CompanyRepository {
    fun findById(id: CompanyId): Company?
    fun existsByAtsBoard(atsBoard: AtsBoard): Boolean
    fun findAll(): List<Company>
    fun save(company: Company): Company
}