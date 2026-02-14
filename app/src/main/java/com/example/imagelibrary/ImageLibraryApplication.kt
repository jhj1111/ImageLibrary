package com.example.imagelibrary

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ImageLibraryApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // 필요한 초기화 코드
    }
    companion object {
        private lateinit var instance: ImageLibraryApplication
        fun getInstance(): ImageLibraryApplication = instance
    }
}