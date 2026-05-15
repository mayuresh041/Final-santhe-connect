package com.santheconnect.app.di

import android.content.Context
import androidx.room.Room
import com.santheconnect.app.data.local.LocationDao
import com.santheconnect.app.data.local.SantheDatabase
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
    fun provideSantheDatabase(@ApplicationContext context: Context): SantheDatabase {
        return Room.databaseBuilder(
            context,
            SantheDatabase::class.java,
            "santhe_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideLocationDao(database: SantheDatabase): LocationDao {
        return database.locationDao()
    }
}
