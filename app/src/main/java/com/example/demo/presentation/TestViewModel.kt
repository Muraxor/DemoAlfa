package com.example.demo.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.data.PaymentRepositoryImpl
import com.example.demo.domain.PaymentRepository
import com.example.demo.domain.PaymentRequest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TestViewModel() : ViewModel() {

    private val repository: PaymentRepository = PaymentRepositoryImpl()

    private val _uiState = MutableStateFlow(TestUiState())
    val uiState = _uiState.asStateFlow()

    fun onCardNumberChanged(value: String) {
        _uiState.update {
            it.copy(cardNumber = CardNumber(value))
        }
    }

    fun onCardOwnerChanged(value: String) {
        _uiState.update {
            it.copy(cardOwner = CardOwner(value))
        }
    }

    fun onCardExpireDateChanged(value: String) {
        _uiState.update {
            it.copy(expireDate = CardExpireDate(value))
        }
    }

    fun onCardCVVChanged(value: String) {
        _uiState.update {
            it.copy(cvv = CardCVV(value))
        }
    }

    fun onButtonClicked() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    errors = emptyMap(),
                    isLoading = true
                )
            }

            try {
                val request = _uiState.value.run {
                    //todo
                    PaymentRequest(
                        cardNumber = cardNumber.value,
                        cardOwner = cardOwner.value,
                        expiredAt = expireDate.value,
                        cvv = cvv.value,
                    )
                }

                val result = repository.validate(request)

                _uiState.update {
                    it.copy(
                        errors = result.mapValues { entry ->
                            entry.value.joinToString()
                        } //todo )))
                    )
                }
            } catch (e: Exception) {
                if (e is CancellationException) throw e
                // handle
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}


