package com.example.settings.ui.contract

import com.example.settings.data_store.SettingContainer

interface SettingsRepository {
    suspend fun saveSetting(periodic: Long, delayed: Long)
    fun getCurrentSetting(): SettingContainer
}