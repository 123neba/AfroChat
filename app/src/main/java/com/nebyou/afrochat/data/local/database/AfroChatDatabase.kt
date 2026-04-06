package com.nebyou.afrochat.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nebyou.afrochat.data.local.entities.MessageEntity
import com.nebyou.afrochat.data.local.entities.OutboxEntity
import com.nebyou.afrochat.data.local.entities.SyncMetadataEntity
import com.nebyou.afrochat.data.local.entities.UserEntity

@Database(
    entities = [
        UserEntity::class,
        MessageEntity::class,
        OutboxEntity::class,
        SyncMetadataEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AfroChatDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun messageDao(): MessageDao
    abstract fun outboxDao(): OutboxDao
    abstract fun syncMetadataDao(): SyncMetadataDao
}
