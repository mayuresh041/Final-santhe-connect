package com.santheconnect.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [LocationEntity::class], version = 1, exportSchema = false)
abstract class SantheDatabase : RoomDatabase() {
    abstract fun locationDao(): LocationDao
}
