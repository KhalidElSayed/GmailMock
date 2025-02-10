package com.kelsayed.data.di

import com.kelsayed.data.repository.EmailRepositoryImpl
import com.kelsayed.domain.repository.EmailRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindEmailRepository(repo: EmailRepositoryImpl): EmailRepository
}