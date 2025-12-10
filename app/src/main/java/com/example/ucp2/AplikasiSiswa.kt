package com.example.ucp2

import android.app.Application
import com.example.ucp2.repositori.ContainerApp
import com.example.ucp2.repositori.ContainerDataApp

class AplikasiSiswa: Application () {
    lateinit var container : ContainerApp


    override fun onCreate (){
        super.onCreate()
        container = ContainerDataApp(this)
    }
}