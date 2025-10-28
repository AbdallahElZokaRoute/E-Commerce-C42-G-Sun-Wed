package com.route.data.repository.di

import com.route.data.dataSource.remote.auth.AuthRemoteDataSourceImpl
import com.route.data.repository.auth.AuthRepositoryImpl
import com.route.domain.repository.auth.AuthRemoteDataSource
import com.route.domain.repository.auth.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthModule {
    @Binds
    @Singleton
    abstract fun providesAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun providesAuthDataSource(impl: AuthRemoteDataSourceImpl): AuthRemoteDataSource

}
