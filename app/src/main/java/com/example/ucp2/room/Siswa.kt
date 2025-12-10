package com.example.ucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "tblSiswa")
data class Siswa(
    @PrimaryKey(autoGenerate = true)
    val id : Int =0,
    val nama : String,
    val gender : String,
    val alamat : String,
    val nim : String,
    val kelas : String,
    val angkatan : String
)
