package com.example.loterial.view.lotofacil

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.loterial.R
import com.example.loterial.controller.validateInput
import com.example.loterial.ui.component.AutoTextDropDown
import com.example.loterial.ui.component.LoButtomGenerate
import com.example.loterial.ui.component.LoItemType
import com.example.loterial.ui.component.LoNumberTextField
import com.example.loterial.ui.theme.LoterialTheme
import com.example.loterial.viewmodels.BetViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LotoFacilScreen(onBackClick: () -> Unit, onMenuClick: (String) -> Unit, betViewModel: BetViewModel = viewModel(factory = BetViewModel.Factory)) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {

        Scaffold(
            topBar = {
                TopAppBar(
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                        }
                    },
                    title = { Text("Apostar")},
                    actions = {
                        IconButton(onClick = {
                            onMenuClick("megasena")
                        }) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.List, contentDescription = "")
                        }
                    }
                )
            }
        ) {paddingValues ->
            LotoFacilContentScreen(
                modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
                betViewModel = betViewModel
            )
        }

    }
}

@Composable
fun LotoFacilContentScreen(modifier: Modifier, betViewModel: BetViewModel) {

    var numberValue by remember { mutableStateOf("") }
    var betsValue by remember { mutableStateOf("") }

    val snackBarHostState = remember { SnackbarHostState() }

    val rules = stringArrayResource(id = R.array.array_bet_rules)
    var selectedItem by remember { mutableStateOf(rules.first()) }

    val rule = rules.indexOf(selectedItem)

    Column(
        Modifier.padding(top = 50.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        LoItemType(stringResource(id = R.string.lotofacil), R.drawable.trevo_pink)

        Text(
            text = stringResource(id = R.string.announcement_lotofacil),
            textAlign = TextAlign.Center,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(20.dp)
        )

        LoNumberTextField(
            value = numberValue,
            label = R.string.lotofacil_rule,
            placeholder = R.string.quantity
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

        Column(modifier = Modifier.width(280.dp)) {
            AutoTextDropDown(
                label = stringResource(id = R.string.bet_rule),
                initial = selectedItem,
                list = rules.toList()
            ) {
                selectedItem = it
            }
        }

        LoButtomGenerate(
            name = stringResource(id = R.string.lotofacil),
            rule = rule,
            betViewModel = betViewModel,
            minNumber = 15,
            maxNumber = 20,
            qtdNumbers = numberValue,
            qtdBets = betsValue,
            snackBarHostState = snackBarHostState,
            errorNumber = stringResource(id = R.string.error_numbers_lotofacil)
        )


    }

    Box {
        SnackbarHost(
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 40.dp),
            hostState = snackBarHostState
        )
    }

}


@Preview(showBackground = true)
@Composable
fun QuinaPreview() {
    LoterialTheme {
        LotoFacilScreen(onBackClick = {}, onMenuClick = {})
    }
}