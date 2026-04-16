package com.irsc.kotlinnativedemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform