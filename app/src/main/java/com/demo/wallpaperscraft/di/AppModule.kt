package com.demo.wallpaperscraft.di

import android.content.Context
import com.demo.wallpaperscraft.util.PrefsHelper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePrefsHelper(@ApplicationContext context: Context): PrefsHelper {
        return PrefsHelper(context)
    }

    // Các provider khác có thể ở đây...
}