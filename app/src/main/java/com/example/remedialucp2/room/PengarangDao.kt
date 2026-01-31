package com.example.remedialucp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PengarangDao {
    @Query("SELECT * FROM tblPengarang")
    fun getAllPengarang(): Flow<List<Pengarang>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPengarang(pengarang: Pengarang)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBukuPengarang(relasi: BukuPengarang)
}