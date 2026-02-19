package com.example.database.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.database.entity.ImageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ImageDao {
    // PagingSource를 반환하면 Room이 자동으로 Paging3와 연동됩니다.
    @Query("SELECT * FROM images ORDER BY indexInResponse ASC")
    fun getPagingSource(): PagingSource<Int, ImageEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(images: List<ImageEntity>)

    @Query("DELETE FROM images")
    suspend fun clearAll()

    @Query("SELECT * FROM images WHERE id = :id")
    fun getImageById(id: String): Flow<ImageEntity?>
}