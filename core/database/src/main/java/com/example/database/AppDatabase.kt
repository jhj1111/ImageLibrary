package com.example.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.database.dao.BookmarkDao
import com.example.database.dao.ImageDao
import com.example.database.dao.RemoteKeysDao
import com.example.database.entity.BookmarkEntity
import com.example.database.entity.ImageEntity
import com.example.database.entity.RemoteKeysEntity

@Database(
    entities = [ImageEntity::class, RemoteKeysEntity::class, BookmarkEntity::class],
    version = 1,
    exportSchema = false // 포트폴리오용이라 false, 실제 배포 시 true 권장
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun imageDao(): ImageDao
    abstract fun remoteKeysDao(): RemoteKeysDao
    abstract fun bookmarkDao(): BookmarkDao
}