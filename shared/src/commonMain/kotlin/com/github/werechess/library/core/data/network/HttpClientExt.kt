package com.github.werechess.library.core.data.network

import co.touchlab.kermit.Logger
import com.github.werechess.library.core.domain.DataError
import com.github.werechess.library.core.domain.Result
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import java.net.UnknownHostException

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse,
): Result<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (e: SocketTimeoutException) {
        Logger.e(e) { "DBG: Logger -> $e" }
        return Result.Error(DataError.Remote.REQUEST_TIMEOUT)
    } catch (e: UnresolvedAddressException) {
        Logger.e(e) { "DBG: Logger -> $e" }
        return Result.Error(DataError.Remote.NO_INTERNET)
    } catch (e: UnknownHostException) {
        Logger.e(e) { "DBG: Logger -> $e" }
        return Result.Error(DataError.Remote.NO_INTERNET)
    } catch (e: Exception) {
        Logger.e(e) { "DBG: Logger -> $e" }
        currentCoroutineContext().ensureActive()
        return Result.Error(DataError.Remote.UNKNOWN)
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse,
): Result<T, DataError.Remote> {
    return when (response.status.value) {
        in 200..299 -> {
            try {
                Result.Success(response.body<T>())
            } catch (e: NoTransformationFoundException) {
                Logger.e(e) { "DBG: Logger -> $e" }
                Result.Error(DataError.Remote.SERIALIZATION)
            }
        }

        408 -> Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        429 -> Result.Error(DataError.Remote.TOO_MANY_REQUESTS)
        in 500..599 -> Result.Error(DataError.Remote.SERVER)
        else -> Result.Error(DataError.Remote.UNKNOWN)
    }
}
