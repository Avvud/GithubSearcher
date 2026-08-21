package com.example.retrofiapp.Data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FavoriteRepositoryEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteRepositoryDao(): FavoriteRepositoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: android.content.Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = androidx.room.Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
