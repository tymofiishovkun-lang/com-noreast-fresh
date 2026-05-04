package com.noreast.fresh.di

import androidx.room.Room
import com.noreast.fresh.data.database.XQLIDatabase
import org.koin.dsl.module

private const val DB_NAME = "xqli_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = XQLIDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<XQLIDatabase>().cartItemDao() }

    single { get<XQLIDatabase>().orderDao() }
}