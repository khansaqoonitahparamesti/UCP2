package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.repositori.RepositoriSiswa
import com.example.ucp2.room.Siswa

class EntryViewModel ( private val repositoriSiswa: RepositoriSiswa): ViewModel(){
    var uiStateSiswa by mutableStateOf(value = UIStateSiswa())
        private set

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean{
        return with(uiState){
            nama.isNotBlank() && alamat.isNotBlank() && nim.isNotBlank()
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa){
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    suspend fun saveSiswa() {
        repositoriSiswa.insertSiswa(uiStateSiswa.detailSiswa.toSiswa())
    }
}

data class UIStateSiswa(
    val detailSiswa: DetailSiswa = DetailSiswa(),
    val isEntryValid: Boolean = false
)

data class DetailSiswa(
    val id: Int = 0,
    val nama: String = "",
    val gender : String = "",
    val alamat: String = "",
    val nim : String = "",
    val kelas : String = "",
    val angkatan : String = "",
)

fun com.example.ucp2.viewmodel.DetailSiswa.toSiswa(): Siswa = Siswa(
    id = id,
    nama = nama,
    gender = gender,
    alamat = alamat,
    nim = nim,
    kelas = kelas,
    angkatan = angkatan
)

fun Siswa.toUiStateSiswa(isEntryValid: Boolean = false): com.example.ucp2.viewmodel.UIStateSiswa = UIStateSiswa (
    detailSiswa = this.toDetailSiswa(),
    isEntryValid = isEntryValid
)

fun Siswa .toDetailSiswa(): com.example.ucp2.viewmodel.DetailSiswa = DetailSiswa(
    id = id,
    nama = nama,
    alamat = alamat,
    nim = nim,
    kelas = kelas,
    angkatan = angkatan
)