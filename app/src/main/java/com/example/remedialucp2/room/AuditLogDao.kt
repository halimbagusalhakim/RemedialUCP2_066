package com.example.remedialucp2.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditLogDao {
    @Query("SELECT * FROM tblAuditLog ORDER BY waktu DESC")
    fun getAllLogs(): Flow<List<AuditLog>>

    @Insert
    suspend fun insertLog(log: AuditLog)
}