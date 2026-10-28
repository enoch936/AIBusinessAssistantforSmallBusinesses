package com.example.aibusinessassistantforsmallbusinesses.data.sync

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class SyncState {
    LOCAL_ONLY,
    SYNCING,
    SYNCED,
    ERROR
}

data class SyncStatus(
    val state: SyncState = SyncState.LOCAL_ONLY,
    val lastSyncTimestamp: Long = System.currentTimeMillis(),
    val pendingSyncItemsCount: Int = 0
)

object SyncManager {

    private val _syncStatus = MutableStateFlow(SyncStatus())
    val syncStatus: StateFlow<SyncStatus> = _syncStatus.asStateFlow()

    fun triggerSync() {
        _syncStatus.value = SyncStatus(
            state = SyncState.LOCAL_ONLY,
            lastSyncTimestamp = System.currentTimeMillis(),
            pendingSyncItemsCount = 0
        )
    }
}
