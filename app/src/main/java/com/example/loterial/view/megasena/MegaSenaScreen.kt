package com.example.loterial.view.megasena

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loterial.R
import com.example.loterial.controller.validateInput
import com.example.loterial.ui.component.LoButtomGenerate
import com.example.loterial.ui.theme.LoterialTheme
import com.example.loterial.ui.component.LoItemType
import com.example.loterial.ui.component.LoNumberTextField

@Composable
fun MegaScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {

        var numberValue by remember { mutableStateOf("") }
        var betsValue by remember { mutableStateOf("") }

        val snackBarHostState by remember { mutableStateOf(SnackbarHostState()) }
        val scrollState = rememberScrollState()

        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 50.dp).verticalScroll(scrollState)
        ) {

            LoItemType(name = "Mega Sena")

            Text(
                text = stringResource(id = R.string.announcement_megasena),
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(20.dp)
            )


            LoNumberTextField(
                value = numberValue,
                label = R.string.mega_rule,
                placeholder = R.string.quantity,
            ) {
                if (it.length < 3) {
                    numberValue = validateInput(it)
                }
            }

            LoNumberTextField(
                value = betsValue,
                label = R.string.bets,
                placeholder = R.string.bets_quantity,
                imeAction = ImeAction.Done
            ) {
                if (it.length < 3) {
                    betsValue = validateInput(it)
                }
            }

            LoButtomGenerate(
                minNumber = 6,
                maxNumber = 20,
                qtdNumbers = numberValue,
                qtdBets = betsValue,
                snackBarHostState = snackBarHostState,
                errorNumber = stringResource(id = R.string.error_numbers_mega)
            )


        }

        Box {
            SnackbarHost(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 40.dp),
                hostState = snackBarHostState
            )
        }
    }

}






@Preview(showBackground = true)
@Composable
fun MegaPreview() {
    LoterialTheme {
        MegaScreen()
    }
}