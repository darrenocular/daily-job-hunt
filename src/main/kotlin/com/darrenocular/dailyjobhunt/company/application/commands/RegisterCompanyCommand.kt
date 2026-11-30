package com.darrenocular.dailyjobhunt.company.application.commands

data class RegisterCompanyCommand(
    val name: String,
    val atsProvider: String,
    val atsToken: String,
)
