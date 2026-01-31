package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblPengarang")
data class Pengarang(
    @PrimaryKey(autoGenerate = true)
    val idPengarang: Int = 0,
    val namaPengarang: String
)

@Entity(tableName = "tblBukuPengarang", primaryKeys = ["idBuku", "idPengarang"])
data class BukuPengarang(
    val idBuku: String,
    val idPengarang: Int
)