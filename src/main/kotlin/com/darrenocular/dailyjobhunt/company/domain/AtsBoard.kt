package com.darrenocular.dailyjobhunt.company.domain

import com.darrenocular.dailyjobhunt.shared.Outcome
import com.darrenocular.dailyjobhunt.shared.flatMap
import com.darrenocular.dailyjobhunt.shared.map

data class AtsBoard(
    val provider: AtsProvider,
    val token: AtsToken,
) {
    companion object {
        fun parse(provider: String, token: String): Outcome<AtsBoard> =
            AtsProvider.parse(provider).flatMap { provider ->
                AtsToken.parse(token).map { token -> AtsBoard(provider, token) }
            }
    }
}
