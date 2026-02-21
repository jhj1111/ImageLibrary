package com.example.model

/**
 * 환경설정 등 저장
 * bookmark, theme(예정) 등 설정
 */
data class UserData(
    val bookmarkedImagesResources: Set<String>,
)