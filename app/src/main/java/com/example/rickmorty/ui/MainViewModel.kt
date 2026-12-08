package com.example.rickmorty.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickmorty.data.Character
import com.example.rickmorty.data.Network
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _characters = mutableStateOf<List<Character>>(emptyList())
    val characters: State<List<Character>> = _characters

    private val _selected = mutableStateOf<Character?>(null)
    val selected: State<Character?> = _selected

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    fun loadAll() {
        viewModelScope.launch {
            try {
                _error.value = null
                _characters.value = Network.api.getAllCharacters().results
            } catch (e: Exception) {
                _error.value = "Błąd: ${e.message}"
            }
        }
    }

    fun loadById(id: Int) {
        viewModelScope.launch {
            try {
                _error.value = null
                _selected.value = Network.api.getCharacter(id)
            } catch (e: Exception) {
                _error.value = "Błąd: ${e.message}"
            }
        }
    }
}
