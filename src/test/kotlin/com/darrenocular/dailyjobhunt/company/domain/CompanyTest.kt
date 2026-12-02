package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.shouldBeFailure
import com.darrenocular.dailyjobhunt.shared.shouldBeOk
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.string.shouldBeUUID
import io.kotest.matchers.types.shouldBeSameInstanceAs
import io.kotest.matchers.types.shouldNotBeSameInstanceAs
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class CompanyTest {
    private val defaultAtsBoard = AtsBoard.parse(provider = "GREENHOUSE", token = "test-company").shouldBeOk()

    private fun companyName(value: String): CompanyName = CompanyName.parse(value).shouldBeOk()

    @Nested
    inner class Creation {
        @Test
        fun `create should create a company with a generated id`() {
            val name = companyName("  Test Company  ")
            val company = Company.create(name = name, atsBoard = defaultAtsBoard)

            company.id.value.toString().shouldBeUUID()
            company.id.shouldNotBe(Company.create(name = name, atsBoard = defaultAtsBoard).id)
            company.name.shouldBe(name)
            company.name.value.shouldBe("Test Company")
            company.atsBoard.shouldBe(defaultAtsBoard)
        }

        @Test
        fun `rehydrate should preserve the stored id and attributes`() {
            val id = CompanyId.generate()
            val name = companyName("Test Company")

            val company = Company.rehydrate(id = id, name = name, atsBoard = defaultAtsBoard)

            company.id.shouldBe(id)
            company.name.shouldBe(name)
            company.atsBoard.shouldBe(defaultAtsBoard)
        }

        @ParameterizedTest
        @ValueSource(strings = ["", "   ", "\t\n"])
        fun `CompanyName parse should fail with BlankName if the name is blank`(blankName: String) {
            CompanyName.parse(blankName).shouldBeFailure(CompanyError.BlankName)
        }

        @ParameterizedTest
        @ValueSource(strings = ["", "   ", "\t\n"])
        fun `AtsBoard parse should fail with BlankAtsToken if the token is blank`(blankToken: String) {
            AtsBoard.parse(provider = "GREENHOUSE", token = blankToken)
                .shouldBeFailure(CompanyError.BlankAtsToken)
        }

        @Test
        fun `AtsBoard parse should fail with UnknownAtsProvider if the provider is unknown`() {
            AtsBoard.parse(provider = "workday", token = "test-company")
                .shouldBeFailure(CompanyError.UnknownAtsProvider("workday"))
        }
    }

    @Nested
    inner class Update {
        @Test
        fun `updateName should return a new Company without modifying the original`() {
            val original = Company.create(name = companyName("Stripe"), atsBoard = defaultAtsBoard)
            val newName = companyName("Stripe Inc")
            val updated = original.updateName(newName)

            original.shouldNotBeSameInstanceAs(updated)
            original.name.value.shouldBe("Stripe")
            updated.name.shouldBe(newName)
            updated.id.shouldBe(original.id)
            updated.atsBoard.shouldBe(original.atsBoard)
        }

        @Test
        fun `updateName should return same reference if name is identical`() {
            val original = Company.create(name = companyName("Stripe"), atsBoard = defaultAtsBoard)
            val same = original.updateName(companyName("Stripe"))

            original.shouldBeSameInstanceAs(same)
        }

        @Test
        fun `updateAtsBoard should return a new Company with updated AtsBoard`() {
            val original = Company.create(name = companyName("Canva"), atsBoard = defaultAtsBoard)
            val newBoard = AtsBoard.parse(provider = "LEVER", token = "canva").shouldBeOk()
            val updated = original.updateAtsBoard(newBoard)

            original.shouldNotBeSameInstanceAs(updated)
            original.atsBoard.shouldBe(defaultAtsBoard)
            updated.atsBoard.shouldBe(newBoard)
            updated.id.shouldBe(original.id)
            updated.name.shouldBe(original.name)
        }

        @Test
        fun `updateAtsBoard should return same reference if AtsBoard is unchanged`() {
            val original = Company.create(name = companyName("Canva"), atsBoard = defaultAtsBoard)
            val same = original.updateAtsBoard(AtsBoard.parse(provider = "GREENHOUSE", token = "test-company").shouldBeOk())

            original.shouldBeSameInstanceAs(same)
        }
    }

    @Nested
    inner class Equality {
        @Test
        fun `companies with same id should be equal regardless of attributes`() {
            val id = CompanyId.generate()
            val c1 = Company.rehydrate(id = id, name = companyName("Acme A"), atsBoard = defaultAtsBoard)
            val c2 = Company.rehydrate(
                id = id,
                name = companyName("Acme B"),
                atsBoard = AtsBoard.parse(provider = "LEVER", token = "other").shouldBeOk(),
            )

            c1.shouldBe(c2)
            c1.hashCode().shouldBe(c2.hashCode())
        }

        @Test
        fun `companies with different ids should not be equal even if attributes match`() {
            val c1 = Company.create(name = companyName("Acme"), atsBoard = defaultAtsBoard)
            val c2 = Company.create(name = companyName("Acme"), atsBoard = defaultAtsBoard)

            c1.shouldNotBe(c2)
        }
    }
}
