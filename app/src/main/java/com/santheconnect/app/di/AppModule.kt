package com.santheconnect.app.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    // Add other app-level dependencies here (like Gemini AI client, Network, etc.)
}
