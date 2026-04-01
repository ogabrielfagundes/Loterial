package com.example.loterial.ui.component

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.loterial.R
import com.example.loterial.controller.numberGenerator
import com.example.loterial.ui.theme.Green
import kotlinx.coroutines.launch


@Composable
fun LoButtomGenerate(
    minNumber: Int,
    maxNumber: Int,
    qtdNumbers: String,
    qtdBets: String,
    snackBarHostState: SnackbarHostState,
    errorBets: String = stringResource(id = R.string.error_bets),
    errorNumber: String
) {
    Column(
        modifier = Modifier.wrapContentSize()
    ) {
        var showAlertDialog by remember { mutableStateOf(false) }
        val scope = rememberCoroutineScope()
        var result by remember { mutableStateOf("") }
        val keyboardController = LocalSoftwareKeyboardController.current


        Column(

        ) {

            OutlinedButton(
                enabled = qtdNumbers.isNotEmpty() && qtdBets.isNotEmpty(),
                onClick = {
                    val bets = qtdBets.toInt()
                    val numbers = qtdNumbers.toInt()

                    if (bets < 1 || bets > 10) {
                        scope.launch {
                            snackBarHostState.showSnackbar(errorBets)
                        }
                    } else if (numbers < minNumber || numbers > maxNumber) {
                        scope.launch {
                            snackBarHostState.showSnackbar(errorNumber)
                        }
                    } else {
                        result = ""
                        for(i in 1.. bets) {
                            result += "[$i]"
                            result += numberGenerator(numbers)
                            result += "\n"
                        }
                        showAlertDialog = true
                    }
                    keyboardController?.hide()
                }) {
                Text(stringResource(id = R.string.bets_generate))
            }
        }

        if (showAlertDialog) {
            AlertDialog(
                onDismissRequest = {},
                confirmButton = {
                    TextButton(onClick = {showAlertDialog = false}) {
                        Text(text = stringResource(id = android.R.string.ok))
                    }
                },
                dismissButton = {
                    TextButton(onClick = {showAlertDialog = false}) {
                        Text(text = stringResource(id = android.R.string.cancel))
                    }
                },
                title = {
                    Text(text = stringResource(id = R.string.app_name))
                },
                text = {
                    Text(text = result)
                }
            )
        }
    }
}

@Composable
fun LoNumberTextField(
    value: String,
    @StringRes label: Int,
    @StringRes placeholder: Int,

    imeAction: ImeAction = ImeAction.Next,
    onValueChanged: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        maxLines = 1,
        label = {
            Text(stringResource(id = label))
        },
        placeholder = {
            Text(stringResource(id = placeholder))
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = imeAction
        ),
        onValueChange = onValueChanged
    )
}

@Composable
fun LoItemType(
    name: String,
    @DrawableRes icon: Int = R.drawable.trevo,
    bgColor: Color = Color.Transparent,
    color: Color = Color.Black
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .wrapContentSize()
            .background(bgColor)
            .padding(10.dp)
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = stringResource(id = R.string.trevo),
            modifier = Modifier
                .size(100.dp)
                .padding(10.dp)
        )

        Text(
            text = name,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LoNumberTextFieldPreview() {
    LoNumberTextField(
        value = "",
        label = R.string.trevo,
        placeholder = R.string.mega_rule,
        imeAction = ImeAction.Done
    ) {}
}

@Preview(showBackground = true)
@Composable
fun LoItemTypePreview() {
    LoItemType(
        name = "Mega Sena",
        color = Color.White,
        bgColor = Green
    )
}
