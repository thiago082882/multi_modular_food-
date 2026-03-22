package com.example.multi_modular_food

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform