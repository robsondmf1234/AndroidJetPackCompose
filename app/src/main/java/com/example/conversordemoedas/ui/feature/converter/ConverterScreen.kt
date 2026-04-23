package com.example.conversordemoedas.ui.feature.converter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.conversordemoedas.R
import com.example.conversordemoedas.ui.components.CurrencyField
import com.example.conversordemoedas.ui.theme.ConversorDeMoedasTheme

@Composable
fun ConverterScreen() {

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConverterContent() {
    Scaffold(
        modifier = Modifier
            .imePadding(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Conversor de Moedas",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPaddings ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPaddings)
                .padding(16.dp)
                .consumeWindowInsets(innerPaddings)
                .systemBarsPadding()
        ) {
            Box(
                contentAlignment = Alignment.Center
            ) {
                Column {
                    CurrencyField(
                        currencies = listOf("USD", "EUR", "BRL"),
                        selectedCurrency = "BRL",
                        currencyAmount = "",
                        onCurrencySelected = {},
                        onCurrencyAmountChanged = {}
                    )
                    CurrencyField(
                        currencies = listOf("USD", "EUR", "BRL"),
                        selectedCurrency = "USD",
                        currencyAmount = "",
                        onCurrencySelected = {},
                        onCurrencyAmountChanged = {},
                        modifier = Modifier
                            .padding(top = 8.dp)
                    )
                }
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    border = BorderStroke(
                        width = 0.5.dp,
                        color = Color.LightGray
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.arrow_downward_alt),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(4.dp)
                    )
                }
            }
            Box(
                modifier = Modifier
                    .weight(1f)
            ) { }
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                contentPadding = PaddingValues(vertical = 16.dp)

            ) {
                Text(
                    text = "Conversor de Moeda"
                )
            }
        }
    }
}


@Preview
@Composable
private fun ConverterContentPreview() {
    ConversorDeMoedasTheme {
        ConverterContent()
    }
}
