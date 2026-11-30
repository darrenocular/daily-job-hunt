package com.darrenocular.dailyjobhunt.company.domain

interface CompanyRepository {
    fun findById(id: CompanyId): Company?
    fun findByAtsBoard(atsBoard: AtsBoard): Company?
    fun findAll(): List<Company>
    fun save(company: Company): Company
}