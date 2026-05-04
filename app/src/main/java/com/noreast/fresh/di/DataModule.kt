package com.noreast.fresh.di

import com.noreast.fresh.data.repository.CartRepository
import com.noreast.fresh.data.repository.XQLIOnboardingRepo
import com.noreast.fresh.data.repository.OrderRepository
import com.noreast.fresh.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        XQLIOnboardingRepo(
            xqliOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}