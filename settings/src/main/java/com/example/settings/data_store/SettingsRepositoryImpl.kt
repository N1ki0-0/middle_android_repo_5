package com.example.settings.data_store

import com.example.settings.ui.contract.DataStoreService
import com.example.settings.ui.contract.SettingsRepository

class SettingsRepositoryImpl(
    private val dataStoreService: DataStoreService
) : SettingsRepository {
    override suspend fun saveSetting(periodic: Long, delayed: Long) =
        dataStoreService.saveSetting(periodic, delayed)

    override fun getCurrentSetting(): SettingContainer =
        dataStoreService.settingData.value
}