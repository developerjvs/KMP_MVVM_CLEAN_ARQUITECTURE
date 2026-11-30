package com.example.practicekmpaplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform