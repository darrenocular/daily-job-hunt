package com.darrenocular.dailyjobhunt.shared

import java.util.UUID

private val UUID_FORMAT =
    Regex("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$")

fun String.toUuidOrNull(): UUID? {
    val trimmed = trim()
    return if (UUID_FORMAT.matches(trimmed)) UUID.fromString(trimmed) else null
}
