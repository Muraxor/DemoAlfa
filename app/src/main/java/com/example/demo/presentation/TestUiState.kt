package com.example.demo.presentation

data class TestUiState(
    val cardNumber: CardNumber = CardNumber(""),
    val cardOwner: CardOwner = CardOwner(""),
    val expireDate: CardExpireDate = CardExpireDate(""), //
    val cvv: CardCVV = CardCVV(""),
    val isLoading: Boolean = false,
    val errors: Map<Field, String> = emptyMap()//
)

sealed interface Field {
    val value: String
}

@JvmInline
value class CardNumber(override val value: String) : Field

@JvmInline
value class CardOwner(override val value: String) : Field

@JvmInline
value class CardExpireDate(override val value: String) : Field

@JvmInline
value class CardCVV(override val value: String) : Field
