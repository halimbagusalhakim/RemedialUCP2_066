package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblAuditLog")
data class AuditLog(
    @PrimaryKey(autoGenerate = true)
    val idLog: Int = 0,
    val deskripsi: String,
    val dataSebelum: String,
    val dataSesudah: String,
    val waktu: Long = System.currentTimeMillis()
)