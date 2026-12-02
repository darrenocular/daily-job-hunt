package com.darrenocular.dailyjobhunt.shared

import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import java.util.UUID

class UuidTest {
    private val canonicalUuid = "123e4567-e89b-12d3-a456-426614174000"

    @Test
    fun `toUuidOrNull should accept a canonical uuid`() {
        canonicalUuid.toUuidOrNull().shouldBe(UUID.fromString(canonicalUuid))
    }

    @Test
    fun `toUuidOrNull should accept uppercase and surrounding whitespace`() {
        "  ${canonicalUuid.uppercase()}  ".toUuidOrNull().shouldBe(UUID.fromString(canonicalUuid))
    }

    @ParameterizedTest
    @ValueSource(strings = ["", "   ", "not-a-uuid", "123e4567e89b12d3a456426614174000"])
    fun `toUuidOrNull should reject malformed input`(value: String) {
        value.toUuidOrNull().shouldBeNull()
    }

    @ParameterizedTest
    @ValueSource(strings = ["1-1-1-1-1", "0-0-0-0-0"])
    fun `toUuidOrNull should reject short hex groups that UUID fromString silently pads`(value: String) {
        UUID.fromString(value).toString().shouldNotBe(value)

        value.toUuidOrNull().shouldBeNull()
    }
}
