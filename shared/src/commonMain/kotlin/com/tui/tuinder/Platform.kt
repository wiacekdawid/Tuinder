package com.tui.tuinder

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform