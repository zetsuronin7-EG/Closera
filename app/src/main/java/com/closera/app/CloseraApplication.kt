package com.closera.app

import android.app.Application
import com.closera.app.di.AppContainer
import com.closera.app.di.CloseraAppContainer

class CloseraApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = CloseraAppContainer(this)
    }
}
