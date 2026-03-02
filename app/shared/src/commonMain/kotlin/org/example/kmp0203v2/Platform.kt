package org.example.kmp0203v2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform