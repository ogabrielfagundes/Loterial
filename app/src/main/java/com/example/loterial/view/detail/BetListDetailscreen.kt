package com.example.loterial.view.detail

import android.icu.text.SimpleDateFormat
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.loterial.App
import com.example.loterial.R
import com.example.loterial.data.Bet
import com.example.loterial.ui.theme.LoterialTheme
import com.example.loterial.viewmodels.BetListDetailViewModel
import java.util.Locale

@Composable
fun BetListDetailScreen(
    betViewModel: BetListDetailViewModel = viewModel(factory = BetListDetailViewModel.Factory)
) {
    val bets = betViewModel.bets.collectAsState().value
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale("pt", "BR"))

    Surface(
        modifier = Modifier.fillMaxSize().padding(top = 50.dp, start = 10.dp, end = 10.dp, bottom = 50.dp),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn {
            itemsIndexed(bets) {index, bet ->
                // [1] [data] 1-2-3-4
                Text(
                    stringResource(id = R.string.list_response,
                        index,
                        sdf.format(bet.date),
                        bet.numbers),
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp)
                )
            }
        }
    }
    val db = (LocalContext.current.applicationContext as App).db

//    Thread {
//        val res =  db.betDao().getNumbersByType(type)
//        bets.clear()
//        bets.addAll(res)
//    }.start()

}


@Preview(showBackground = true)
@Composable
fun BetListDetailPreview() {
    LoterialTheme {
        BetListDetailScreen()
    }
}