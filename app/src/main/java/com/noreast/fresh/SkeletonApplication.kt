package com.noreast.fresh

import android.app.Application
import com.noreast.fresh.di.dataModule
import com.noreast.fresh.di.dispatcherModule
import com.noreast.fresh.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class XQLIApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@XQLIApplication)
            modules(appModules)
        }
    }
}