package com.noreast.fresh.di

import com.noreast.fresh.ui.viewmodel.AppViewModel
import com.noreast.fresh.ui.viewmodel.CartViewModel
import com.noreast.fresh.ui.viewmodel.CheckoutViewModel
import com.noreast.fresh.ui.viewmodel.XQLIOnboardingVM
import com.noreast.fresh.ui.viewmodel.OrderViewModel
import com.noreast.fresh.ui.viewmodel.ProductDetailsViewModel
import com.noreast.fresh.ui.viewmodel.ProductViewModel
import com.noreast.fresh.ui.viewmodel.XQLISplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        XQLISplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        XQLIOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}