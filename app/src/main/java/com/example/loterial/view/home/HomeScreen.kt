package com.example.loterial.view.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.loterial.R
import com.example.loterial.model.MainItem
import com.example.loterial.ui.theme.Blue
import com.example.loterial.ui.theme.Green
import com.example.loterial.ui.theme.LoterialTheme
import com.example.loterial.ui.component.LoItemType
import com.example.loterial.ui.theme.Purple40
import com.example.loterial.ui.theme.Yellow

@Composable
fun HomeScreen(onClick: (MainItem) -> Unit) {
    val mainItems = mutableListOf(
        MainItem(1, stringResource(id = R.string.megasena), Green, R.drawable.trevo),
        MainItem(2, stringResource(id = R.string.quina), Blue, R.drawable.trevo_blue),
        MainItem(3,stringResource(id = R.string.lotofacil), Purple40,R.drawable.trevo_pink),
        MainItem(4,stringResource(id = R.string.timemania), Yellow,R.drawable.trevo_green)
    )
    Surface(

        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.SpaceAround
        ) {
            items(mainItems) {
                LotteryItem(it) {
                    onClick(it)
                }
            }
        }
        //LotteryItem("Mega sena", onClick = onClick)
    }
}


@Composable
fun LotteryItem(item: MainItem, onClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier
            .wrapContentSize()
            .clickable {
                onClick()
            }
    ) {
        Column(
            modifier = Modifier
                .wrapContentSize()
        ) {
            LoItemType(
                name = item.name,
                icon = item.icon,
                color = Color.White,
                bgColor = item.color
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoterialTheme {
        HomeScreen {}
    }
}