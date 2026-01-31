package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblBuku")
data class Buku(
    @PrimaryKey
    val idBuku: String,
    val judul: String,
    val idKategori: Int,
    val status: String,
    val isDeleted: Boolean = false
)