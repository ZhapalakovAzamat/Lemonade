package com.example.lemonade

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform