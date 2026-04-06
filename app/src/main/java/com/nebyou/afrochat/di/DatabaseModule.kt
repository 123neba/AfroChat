package com.nebyou.afrochat.di

import android.content.Context
import androidx.room.Room
import com.nebyou.afrochat.data.local.database.AfroChatDatabase
import com.nebyou.afrochat.data.local.database.MessageDao
import com.nebyou.afrochat.data.local.database.OutboxDao
import com.nebyou.afrochat.data.local.database.SyncMetadataDao
import com.nebyou.afrochat.data.local.database.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AfroChatDatabase {
        return Room.databaseBuilder(
            context,
            AfroChatDatabase::class.java,
            "afrochat_db"
        ).build()
    }

    @Provides
    fun provideUserDao(db: AfroChatDatabase): UserDao = db.userDao()

    @Provides
    fun provideMessageDao(db: AfroChatDatabase): MessageDao = db.messageDao()

    @Provides
    fun provideOutboxDao(db: AfroChatDatabase): OutboxDao = db.outboxDao()

    @Provides
    fun provideSyncMetadataDao(db: AfroChatDatabase): SyncMetadataDao = db.syncMetadataDao()
}
