package com.example.remedialucp2.repositori

import com.example.remedialucp2.room.BukuPengarang
import com.example.remedialucp2.room.Pengarang
import com.example.remedialucp2.room.PengarangDao
import kotlinx.coroutines.flow.Flow

interface RepositoriPengarang {
    fun getAllPengarangStream(): Flow<List<Pengarang>>
    suspend fun insertPengarang(pengarang: Pengarang)
    suspend fun insertBukuPengarang(relasi: BukuPengarang)
}

class OfflineRepositoriPengarang(
    private val pengarangDao: PengarangDao
) : RepositoriPengarang {
    override fun getAllPengarangStream(): Flow<List<Pengarang>> = pengarangDao.getAllPengarang()
    override suspend fun insertPengarang(pengarang: Pengarang) = pengarangDao.insertPengarang(pengarang)
    override suspend fun insertBukuPengarang(relasi: BukuPengarang) = pengarangDao.insertBukuPengarang(relasi)
}