package com.example.remedialucp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriBuku: RepositoriBuku
) : ViewModel() {
    private val idBuku: String = checkNotNull(savedStateHandle["idBuku"])

    val uiState: StateFlow<BukuUiState> = repositoriBuku.getBukuStream(idBuku)
        .filterNotNull()
        .map { it.toBukuUiState(true) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = BukuUiState()
        )

    suspend fun deleteBuku() {
        val currentBuku = uiState.value.buku
        if (currentBuku.status != "Dipinjam") {
            repositoriBuku.softDeleteBuku(idBuku)
        }
    }
}