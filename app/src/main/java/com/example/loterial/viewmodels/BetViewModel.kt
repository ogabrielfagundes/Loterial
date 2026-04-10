package com.example.loterial.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.loterial.App
import com.example.loterial.controller.numberGenerator
import com.example.loterial.data.Bet
import com.example.loterial.data.BetRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Random

class BetViewModel(
    private val betRepository: BetRepository
) : ViewModel() {

    // 1. USANDO COMPOSE STATE
    var numberValue by mutableStateOf("")
        private set
    var betsValue by mutableStateOf("")
        private set

    // 2. USANDO LIVE DATA
    private var _result = MutableLiveData("")
    val result: LiveData<String>
        get() = _result

    private var _showAlert = MutableLiveData(false)
    val showAlert: LiveData<Boolean>
        get() = _showAlert

    val numbers = mutableStateListOf<String>()

    fun updateQtdNumbers(newNumber: String) {
        if (newNumber.length < 3) {
            numberValue = validateInput(newNumber)
        }
    }

    fun updateQtdBets(newBet: String) {
        if (newBet.length < 3) {
            betsValue = validateInput(newBet)
        }
    }

    fun validateInput(input: String): String {
        val filteredChars = input.filter { char ->
            char in "0123456789"
        }
        return filteredChars
    }

    fun updateNumbers(rule: Int) {
        _result.value = ""
        numbers.clear()


        for(i in 1.. betsValue.toInt()) {
            val res = numberGenerator(numberValue.toInt(), rule)
            numbers.add(res)
            _result.value += "[$i] "
            _result.value += res
            _result.value += "\n\n"
        }
        _showAlert.value = true
    }

    fun dismissAlert() {
        _showAlert.value = false
    }

    fun numberGenerator(qtd: Int, rule: Int): String {
        val numbers = mutableSetOf<Int>()

        while (true) {
            val n = Random().nextInt(60)
            if (rule == 1) {
                if (n % 2 == 0) continue
            } else if (rule == 2) {
                if (n % 2 != 0) continue
            }
            numbers.add(n + 1)
            if (numbers.size == qtd.toInt()) {
                break
            }
        }

        return numbers.joinToString(" - ")
    }

    fun saveBet(type: String) {
        viewModelScope.launch {
            for (num in numbers) {
                val bet = Bet(type = type, numbers = num)
                betRepository.insertBet(bet)
                dismissAlert()
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    companion object {

        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {

                val application = extras[APPLICATION_KEY]
                val dao = (application as App).db.betDao()
                val repository = BetRepository.getInstance(dao)
                return BetViewModel(repository) as T
            }
        }
    }

}