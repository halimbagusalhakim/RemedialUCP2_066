package com.example.remedialucp2.repositori

import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.room.KategoriDao
import kotlinx.coroutines.flow.Flow

interface RepositoriKategori {
    fun getAllKategoriStream(): Flow<List<Kategori>>
    suspend fun insertKategori(kategori: Kategori)
    suspend fun updateKategori(kategori: Kategori)
    suspend fun deleteKategori(kategori: Kategori)
}

class OfflineRepositoriKategori(
    private val kategoriDao: KategoriDao
) : RepositoriKategori {
    override fun getAllKategoriStream(): Flow<List<Kategori>> = kategoriDao.getAllKategori()
    override suspend fun insertKategori(kategori: Kategori) = kategoriDao.insertKategori(kategori)
    override suspend fun updateKategori(kategori: Kategori) = kategoriDao.updateKategori(kategori)
    override suspend fun deleteKategori(kategori: Kategori) = kategoriDao.deleteKategori(kategori)
}