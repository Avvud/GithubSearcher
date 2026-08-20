package com.example.retrofiapp.Data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteRepositoryDao {
    @Query("SELECT * FROM FavoriteRepositoryEntity")
    fun getAllFavorites(): Flow<List<FavoriteRepositoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteRepositoryEntity)

    @Delete
    suspend fun deleteFavorite(favorite: FavoriteRepositoryEntity)

    @Query("DELETE FROM FavoriteRepositoryEntity WHERE id = :id")
    suspend fun deleteFavoriteById(id: Long)
}
