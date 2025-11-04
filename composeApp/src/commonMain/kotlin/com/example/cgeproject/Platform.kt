package com.example.cgeproject

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform