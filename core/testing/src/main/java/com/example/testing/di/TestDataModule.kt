package com.example.testing.di

import com.example.data.di.RepositoryModule
import com.example.domain.repository.BookmarkRepository
import com.example.domain.repository.ImageRepository
import com.example.domain.repository.UserDataRepository
import com.example.testing.repository.TestBookmarkRepository
import com.example.testing.repository.TestImageRepository
import com.example.testing.repository.TestUserDataRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class]
)
interface TestDataModule {
    @Binds
    @Singleton
    fun bindImageRepository(
        testImageRepository: TestImageRepository
    ): ImageRepository

    @Binds
    @Singleton
    fun bindBookmarkRepository(
        testBookmarkRepository: TestBookmarkRepository
    ): BookmarkRepository

    @Binds
    @Singleton
    fun bindUserDataRepository(
        testUserDataRepository: TestUserDataRepository
    ): UserDataRepository
}
