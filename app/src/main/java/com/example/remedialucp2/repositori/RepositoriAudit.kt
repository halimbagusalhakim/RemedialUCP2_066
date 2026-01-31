package com.example.remedialucp2.repositori

import com.example.remedialucp2.room.AuditLog
import com.example.remedialucp2.room.AuditLogDao
import kotlinx.coroutines.flow.Flow

interface RepositoriAudit {
    fun getAllLogsStream(): Flow<List<AuditLog>>
    suspend fun insertLog(log: AuditLog)
}

class OfflineRepositoriAudit(
    private val auditLogDao: AuditLogDao
) : RepositoriAudit {
    override fun getAllLogsStream(): Flow<List<AuditLog>> = auditLogDao.getAllLogs()
    override suspend fun insertLog(log: AuditLog) = auditLogDao.insertLog(log)
}