package com.jirigongol.meteora

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
