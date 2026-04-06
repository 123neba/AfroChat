package com.nebyou.afrochat.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nebyou.afrochat.data.local.entities.SyncMetadataEntity

@Dao
interface SyncMetadataDao {
    @Query("SELECT value FROM sync_metadata WHERE `key` = :key")
    suspend fun getString(key: String): String?

    @Query("SELECT value FROM sync_metadata WHERE `key` = :key")
    suspend fun getLong(key: String): Long? = getString(key)?.toLongOrNull()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun putString(entity: SyncMetadataEntity)

    suspend fun putLong(key: String, value: Long) {
        putString(SyncMetadataEntity(key, value.toString()))
    }
}
