package com.example.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.demo.presentation.Field
import com.example.demo.presentation.TestViewModel
import com.example.demo.presentation.TestUiState
import com.example.demo.ui.theme.DemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoTheme {
                val testViewModel = viewModel<TestViewModel>()

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
                    topBar = {
                        Text("Оплата", modifier = Modifier.statusBarsPadding())
                    }
                ) { innerPadding ->
                    val state by testViewModel.uiState.collectAsStateWithLifecycle()

                    TestScreen(
                        state = state,
                        onCardNumberChanged = {
                            testViewModel.onCardNumberChanged(it)
                        },
                        onCardOwnerChanged = {
                            testViewModel.onCardOwnerChanged(it)
                        },
                        onCardExpireChanged = {
                            testViewModel.onCardExpireDateChanged(it)
                        },
                        onCardCVVChanged = {
                            testViewModel.onCardCVVChanged(it)
                        },
                        onPayButtonClicked = {
                            testViewModel.onButtonClicked()
                        },
                        modifier = Modifier
                            .padding(innerPadding)
                            .imePadding()
                    )
                }
            }
        }
    }
}

@Composable
fun TestScreen(
    state: TestUiState, //
    onCardNumberChanged: (String) -> Unit,
    onCardOwnerChanged: (String) -> Unit,
    onCardExpireChanged: (String) -> Unit,
    onCardCVVChanged: (String) -> Unit,
    onPayButtonClicked: () -> Unit,
    modifier: Modifier
) {
    val scroll = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scroll)
    ) {
        Text("Оплата")

        val textFieldModifier = Modifier.fillMaxWidth()

        val cardNumberError = state.errors.getOrDefault(state.cardNumber, "")
        val cardOwnerError = state.errors.getOrDefault(state.cardOwner, "")
        val cardExpireDateError = state.errors.getOrDefault(state.expireDate, "")
        val cardCVVError = state.errors.getOrDefault(state.cvv, "")

        DefaultTextField(
            hint = "Номер карты",
            field = state.cardNumber,
            error = cardNumberError,
            onValueChanged = {
                onCardNumberChanged.invoke(it)
            },
            modifier = textFieldModifier
        )

        DefaultTextField(
            hint = "Имя владельца",
            field = state.cardOwner,
            error = cardOwnerError,
            onValueChanged = {
                onCardOwnerChanged.invoke(it)
            },
            modifier = textFieldModifier
        )

        DefaultTextField(
            hint = "Срок действия",
            field = state.expireDate,
            error = cardExpireDateError,
            onValueChanged = {
                onCardExpireChanged.invoke(it)
            },
            modifier = textFieldModifier
        )

        DefaultTextField(
            hint = "CVV",
            field = state.cvv,
            error = cardCVVError,
            onValueChanged = {
                onCardCVVChanged.invoke(it)
            },
            modifier = textFieldModifier
        )

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(
            onClick = {
                onPayButtonClicked.invoke()
            },
            enabled = !state.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Оплатить")
        }
    }
}

@Composable
fun DefaultTextField(
    hint: String,
    field: Field,
    error: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier
) {
    OutlinedTextField(
        modifier = modifier,
        value = field.value,
        onValueChange = {
            onValueChanged.invoke(it)
        },
        label = { Text(hint) },
        supportingText = {
            Text(error, color = Color.Red)
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DemoTheme {
        TestScreen(
            state = TestUiState(),
            onCardNumberChanged = {},
            onCardOwnerChanged = {},
            onCardExpireChanged = {},
            onCardCVVChanged = {},
            onPayButtonClicked = {},
            modifier = Modifier
        )
    }
}