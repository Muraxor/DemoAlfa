package com.example.demo.domain

import com.example.demo.presentation.Field

interface PaymentRepository {

    suspend fun validate(request: PaymentRequest): Map<Field, List<String>>
}

class PaymentRequest(
    val cardNumber: String,
    val cardOwner: String,
    val expiredAt: String,
    val cvv: String
)
