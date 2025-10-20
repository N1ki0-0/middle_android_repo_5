package com.example.settings.di

import com.example.settings.data_store.DataStoreServiceImpl
import com.example.settings.data_store.SettingsRepositoryImpl
import com.example.settings.ui.SettingsViewModel
import com.example.settings.ui.contract.DataStoreService
import com.example.settings.ui.contract.SettingsRepository
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val settingsModule = module {
    single<DataStoreService> { DataStoreServiceImpl(context = androidContext()) }
    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
    viewModel { SettingsViewModel(get()) }
}