package com.example.remedialucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {
    var uiStateBuku by mutableStateOf(BukuUiState())
        private set

    private val idBuku: String = checkNotNull(savedStateHandle["idBuku"])

    init {
        viewModelScope.launch {
            uiStateBuku = repositoriBuku.getBukuStream(idBuku)
                .filterNotNull()
                .first()
                .toBukuUiState(true)
        }
    }

    fun updateUiState(buku: Buku) {
        uiStateBuku = BukuUiState(buku = buku, isEntryValid = validateInput(buku))
    }

    private fun validateInput(buku: Buku): Boolean {
        return buku.judul.isNotBlank() && buku.idKategori != 0
    }

    suspend fun updateBuku() {
        if (validateInput(uiStateBuku.buku)) {
            repositoriBuku.updateBuku(uiStateBuku.buku)
        }
    }
}

fun Buku.toBukuUiState(isEntryValid: Boolean = false): BukuUiState = BukuUiState(
    buku = this,
    isEntryValid = isEntryValid
)