package com.example.remedialucp2.repositori

import com.example.remedialucp2.room.Buku
import com.example.remedialucp2.room.BukuDao
import kotlinx.coroutines.flow.Flow

interface RepositoriBuku {
    fun getAllBukuStream(): Flow<List<Buku>>
    fun getBukuStream(id: String): Flow<Buku?>
    suspend fun insertBuku(buku: Buku)
    suspend fun updateBuku(buku: Buku)
    suspend fun softDeleteBuku(id: String)
}

class OfflineRepositoriBuku(
    private val bukuDao: BukuDao
) : RepositoriBuku {
    override fun getAllBukuStream(): Flow<List<Buku>> = bukuDao.getAllBuku()

    override fun getBukuStream(id: String): Flow<Buku?> = bukuDao.getBuku(id)

    override suspend fun insertBuku(buku: Buku) = bukuDao.insertBuku(buku)

    override suspend fun updateBuku(buku: Buku) = bukuDao.updateBuku(buku)

    override suspend fun softDeleteBuku(id: String) = bukuDao.softDeleteBuku(id)
}