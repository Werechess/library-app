package com.github.werechess.library.core.domain

sealed interface DataError : Error {

    enum class Remote : DataError {
        NO_INTERNET,
        REQUEST_TIMEOUT,
        SERIALIZATION,
        SERVER,
        TOO_MANY_REQUESTS,
        UNKNOWN,
    }

    enum class Local : DataError {
        DISK_FULL,
        UNKNOWN,
    }
}
