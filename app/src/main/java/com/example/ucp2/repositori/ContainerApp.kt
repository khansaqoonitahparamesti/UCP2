package com.example.ucp2.repositori

import android.content.Context
import com.example.ucp2.room.DatabaseSiswa

interface ContainerApp{

    val repositoriSiswa: RepositoriSiswa

}

class ContainerDataApp (private val context : Context):
    com.example.ucp2.repositori.ContainerApp {
    override val repositoriSiswa: RepositoriSiswa by lazy {
        OfflineRepositoriSiswa(DatabaseSiswa.getDatabase(context).SiswaDao())
    }


}