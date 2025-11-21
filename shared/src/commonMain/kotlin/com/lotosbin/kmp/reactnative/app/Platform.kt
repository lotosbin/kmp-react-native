package com.lotosbin.kmp.reactnative.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform