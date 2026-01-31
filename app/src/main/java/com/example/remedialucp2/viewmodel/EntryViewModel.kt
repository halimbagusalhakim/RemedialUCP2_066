package com.example.remedialucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.repositori.RepositoriKategori
import com.example.remedialucp2.room.Buku

class EntryViewModel(
    private val repositoriBuku: RepositoriBuku,
    private val repositoriKategori: RepositoriKategori
) : ViewModel() {
    var uiStateBuku by mutableStateOf(BukuUiState())
        private set

    fun updateUiState(buku: Buku) {
        uiStateBuku = BukuUiState(buku = buku, isEntryValid = validateInput(buku))
    }

    private fun validateInput(buku: Buku): Boolean {
        return buku.idBuku.isNotBlank() && buku.judul.isNotBlank() && buku.idKategori != 0
    }

    suspend fun saveBuku() {
        if (validateInput(uiStateBuku.buku)) {
            repositoriBuku.insertBuku(uiStateBuku.buku)
        }
    }
}

data class BukuUiState(
    val buku: Buku = Buku(
        idBuku = "",
        judul = "",
        idKategori = 0,
        status = "Tersedia"
    ),
    val isEntryValid: Boolean = false
)