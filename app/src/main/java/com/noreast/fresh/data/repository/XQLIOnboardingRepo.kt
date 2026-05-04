package com.noreast.fresh.data.repository

import com.noreast.fresh.data.datastore.XQLIOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class XQLIOnboardingRepo(
    private val xqliOnboardingStoreManager: XQLIOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return xqliOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            xqliOnboardingStoreManager.setOnboardedState(state)
        }
    }
}