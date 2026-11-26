package com.darrenocular.dailyjobhunt.shared

sealed interface DomainError {
    val message: String
}