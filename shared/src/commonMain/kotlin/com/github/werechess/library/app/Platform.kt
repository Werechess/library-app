package com.github.werechess.library.app

enum class PlatformType {
    ANDROID,
    JVM,
}

expect fun getPlatformType(): PlatformType
