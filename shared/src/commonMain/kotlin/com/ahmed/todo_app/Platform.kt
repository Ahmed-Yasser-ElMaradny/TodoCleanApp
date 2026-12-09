package com.ahmed.todo_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
