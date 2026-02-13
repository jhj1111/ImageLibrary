package com.example.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Paging 3 Remote Mediator용 키 테이블
 * 각 아이템(id)이 어떤 페이지에 속하는지, 다음 페이지는 무엇인지 추적합니다.
 */
@Entity(tableName = "remote_keys")
data class RemoteKeysEntity(
    @PrimaryKey
    val id: String, // ImageEntity의 id와 매핑
    val prevKey: Int?,
    val nextKey: Int?
)