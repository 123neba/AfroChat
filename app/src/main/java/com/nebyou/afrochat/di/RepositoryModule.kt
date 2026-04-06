package com.nebyou.afrochat.di

import com.nebyou.afrochat.data.repositories.AuthRepositoryImpl
import com.nebyou.afrochat.data.repositories.ChatRepositoryImpl
import com.nebyou.afrochat.data.repositories.SyncRepositoryImpl
import com.nebyou.afrochat.domain.repositories.IAuthRepository
import com.nebyou.afrochat.domain.repositories.IChatRepository
import com.nebyou.afrochat.domain.repositories.ISyncRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): IAuthRepository

    @Binds
    @Singleton
    abstract fun bindChatRepository(
        impl: ChatRepositoryImpl
    ): IChatRepository

    @Binds
    @Singleton
    abstract fun bindSyncRepository(
        impl: SyncRepositoryImpl
    ): ISyncRepository
}
