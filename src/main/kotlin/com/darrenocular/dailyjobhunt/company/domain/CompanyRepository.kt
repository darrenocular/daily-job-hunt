package com.darrenocular.dailyjobhunt.company.domain

interface CompanyRepository {
    fun findById(id: CompanyId): Company?
    fun findByAtsBoard(atsBoard: AtsBoard): Company?
    fun findAll(): List<Company>
    fun findAllByIds(ids: List<CompanyId>): List<Company>
    fun save(company: Company): Company
    fun delete(company: Company)
}