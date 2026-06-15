package com.pdm0126.a00404425rankeuca20

import android.app.Application
import com.pdm0126.a00404425rankeuca20.data.AppProvider

class Rankeuca20Application : Application() {
    val appProvider by lazy { AppProvider(this) }
}