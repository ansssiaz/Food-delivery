package com.ansssiaz.shared.core.di

import com.ansssiaz.shared.core.data.UserRepositoryImpl
import com.ansssiaz.shared.core.domain.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
interface UserRepositoryModule {
    @Binds
    fun bindUserRepositoryImpl(impl: UserRepositoryImpl): UserRepository
}