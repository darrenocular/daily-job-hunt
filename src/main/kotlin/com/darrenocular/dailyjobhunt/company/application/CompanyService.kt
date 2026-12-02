package com.darrenocular.dailyjobhunt.company.application

import com.darrenocular.dailyjobhunt.company.application.commands.RegisterCompanyCommand
import com.darrenocular.dailyjobhunt.company.domain.AtsBoard
import com.darrenocular.dailyjobhunt.company.domain.Company
import com.darrenocular.dailyjobhunt.company.domain.CompanyError
import com.darrenocular.dailyjobhunt.company.domain.CompanyId
import com.darrenocular.dailyjobhunt.company.domain.CompanyName
import com.darrenocular.dailyjobhunt.company.domain.CompanyRepository
import com.darrenocular.dailyjobhunt.shared.Outcome
import com.darrenocular.dailyjobhunt.shared.getOrElse
import org.springframework.stereotype.Service

@Service
class CompanyService(private val companyRepository: CompanyRepository) {

    fun register(command: RegisterCompanyCommand): Outcome<Company> {
        val companyName = CompanyName.parse(command.name).getOrElse { return Outcome.Failure(it) }
        val atsBoard = AtsBoard.parse(command.atsProvider, command.atsToken).getOrElse { return Outcome.Failure(it) }

        if (companyRepository.existsByAtsBoard(atsBoard)) {
            return Outcome.Failure(CompanyError.AtsBoardAlreadyRegistered(atsBoard))
        }

        val company = Company.create(companyName, atsBoard)
        return Outcome.Success(companyRepository.save(company))
    }

    fun findAll(): List<Company> = companyRepository.findAll()

    fun findById(id: CompanyId): Outcome<Company> = companyRepository.findById(id)
        ?.let { Outcome.Success(it) }
        ?: Outcome.Failure(CompanyError.CompanyNotFound(id))
}