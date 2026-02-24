package com.example.testing.data

import com.example.model.ImageModel
import com.example.model.UserData

val sampleImageModels = listOf(
    ImageModel(
        id = "1",
        imageUrl = "https://i.namu.wiki/i/abZPxKt_L98I8ttqw56pLHtGiR5pAV4YYmpR3Ny3_n0yvff5IDoKEQFof7EbzJUSZ_-uzR5S7tzTzGQ346Qixw.webp",
        thumbnailUrl = "https://i.namu.wiki/i/abZPxKt_L98I8ttqw56pLHtGiR5pAV4YYmpR3Ny3_n0yvff5IDoKEQFof7EbzJUSZ_-uzR5S7tzTzGQ346Qixw.webp",
        aspectRatio = 1.5f,
        blurHash = "LKO2?4%2Tw=w]~RBVZOf00%19Fp/",
        description = "Beautiful sunset over the mountains",
        authorName = "John Doe",
        authorProfileUrl = "https://t1.daumcdn.net/cfile/tistory/2128024255023D8731",
        likes = 120
    ),
    ImageModel(
        id = "2",
        imageUrl = "https://cdn.imweb.me/upload/S20220518fbea59f8e9828/77d99edcb5dbf.jpg",
        thumbnailUrl = "https://cdn.imweb.me/upload/S20220518fbea59f8e9828/77d99edcb5dbf.jpg",
        aspectRatio = 1.0f,
        blurHash = "L6PZf9Dg00_q.w_4RQxZ00ayjsCo",
        description = "City lights at night",
        authorName = "Jane Smith",
        authorProfileUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQojztJL2jlYd6kzONoWUqDrHDk5muwGy0gLP_CfXsB6A&s",
        likes = 85
    ),
    ImageModel(
        id = "3",
        imageUrl = "https://www.palnews.co.kr/news/photo/201801/92969_25283_5321.jpg",
        thumbnailUrl = "https://www.palnews.co.kr/news/photo/201801/92969_25283_5321.jpg",
        aspectRatio = 0.75f,
        blurHash = "L5H2EC=w00%100_4.8YS00~pM{00",
        description = "Ocean waves",
        authorName = "Bob Wilson",
        authorProfileUrl = null,
        likes = 200
    )
)

val sampleUserData = UserData(
    bookmarkedImagesResources = setOf("1", "3")
)
