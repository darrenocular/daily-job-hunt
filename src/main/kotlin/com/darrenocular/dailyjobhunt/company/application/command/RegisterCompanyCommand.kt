package com.darrenocular.dailyjobhunt.company.application.command

data class RegisterCompanyCommand(
    val name: String,
    val atsProvider: String,
    val atsToken: String,
)
