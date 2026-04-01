package com.example.loterial.controller

import java.util.Random

fun validateInput(input: String): String {
    val filteredChars = input.filter { char ->
        char in "0123456789"
    }
    return filteredChars
}

fun numberGenerator(qtd: Int): String {
    val numbers = mutableSetOf<Int>()

    while (true) {
        val n = Random().nextInt(60)
        numbers.add(n + 1)
        if (numbers.size == qtd.toInt()) {
            break
        }
    }

    return numbers.joinToString(" - ")
}