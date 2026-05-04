package com.noreast.fresh.di

import com.noreast.fresh.data.datastore.XQLIOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { XQLIOnboardingPrefs(androidContext()) }
}