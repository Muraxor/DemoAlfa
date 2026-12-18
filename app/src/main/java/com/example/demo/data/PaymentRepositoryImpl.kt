package com.example.demo.data

import com.example.demo.domain.PaymentRepository
import com.example.demo.domain.PaymentRequest
import com.example.demo.presentation.CardCVV
import com.example.demo.presentation.CardExpireDate
import com.example.demo.presentation.CardNumber
import com.example.demo.presentation.CardOwner
import com.example.demo.presentation.Field
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.seconds

class PaymentRepositoryImpl : PaymentRepository {

    private val io = Dispatchers.IO

    override suspend fun validate(request: PaymentRequest): Map<Field, List<String>> =
        withContext(io) {
            delay(3.seconds)
            //todo handle key
            mapOf(
                CardNumber(request.cardNumber) to listOf("Карта не поддерживается"),
                CardOwner(request.cardOwner) to listOf(
                    "Недопустимые символы",
                    "Слишком длинное имя"
                ),
                CardExpireDate(request.expiredAt) to listOf("Срок действия карты истек"),
                CardCVV(request.cvv) to emptyList(),
            )
        }
}