package com.darrenocular.dailyjobhunt.company.domain

class Company private constructor(
    val id: CompanyId,
    val name: CompanyName,
    val atsBoard: AtsBoard,
) {
    companion object {
        fun create(
            name: CompanyName,
            atsBoard: AtsBoard,
        ): Company = Company(
            id = CompanyId.generate(),
            name = name,
            atsBoard = atsBoard,
        )

        fun rehydrate(
            id: CompanyId,
            name: CompanyName,
            atsBoard: AtsBoard,
        ): Company = Company(id, name, atsBoard)
    }

    fun updateName(newName: CompanyName): Company =
        if (name == newName) this
        else Company(
            id = id,
            name = newName,
            atsBoard = atsBoard,
        )

    fun updateAtsBoard(newAtsBoard: AtsBoard): Company =
        if (newAtsBoard == atsBoard) this
        else Company(
            id = id,
            name = name,
            atsBoard = newAtsBoard,
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Company) return false
        return id == other.id
    }

    override fun hashCode(): Int = id.hashCode()

    override fun toString(): String = "Company(id=$id, name='$name', atsBoard=$atsBoard)"
}
