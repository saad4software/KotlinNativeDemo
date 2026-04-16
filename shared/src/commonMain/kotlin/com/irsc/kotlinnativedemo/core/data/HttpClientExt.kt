package com.irsc.kotlinnativedemo.core.data

import com.irsc.kotlinnativedemo.core.domain.DataError
import com.irsc.kotlinnativedemo.core.domain.DataState

import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.ensureActive
import kotlin.coroutines.coroutineContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive


suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): DataState<T, DataError.Remote> {
    val response = try {
        execute()
    } catch(e: SocketTimeoutException) {
        return DataState.Error(DataError.Remote.REQUEST_TIMEOUT, e.message)
    } catch(e: UnresolvedAddressException) {
        return DataState.Error(DataError.Remote.NO_INTERNET, e.message)
    } catch (e: Exception) {
        coroutineContext.ensureActive()
        return DataState.Error(DataError.Remote.UNKNOWN, e.message)
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(
    response: HttpResponse
): DataState<T, DataError.Remote> {
    return when(response.status.value) {
        in 200..299 -> {
            try {
                DataState.Success(response.body<T>())
            } catch(e: NoTransformationFoundException) {
                DataState.Error(DataError.Remote.SERIALIZATION)
            }
        }
        400 -> DataState.Error(DataError.Remote.SERVER, response.extractErrorMessage())
        401 -> DataState.Error(DataError.Remote.SERVER, response.extractErrorMessage())
        408 -> DataState.Error(DataError.Remote.REQUEST_TIMEOUT, response.extractErrorMessage())
        429 -> DataState.Error(DataError.Remote.TOO_MANY_REQUESTS, response.extractErrorMessage())
        in 500..599 -> DataState.Error(DataError.Remote.SERVER, response.extractErrorMessage())
        else -> DataState.Error(DataError.Remote.UNKNOWN, response.extractErrorMessage())
    }
}

suspend fun HttpResponse.extractErrorMessage(): String? {
    return runCatching {
        val rawBody = bodyAsText()
        Json.parseToJsonElement(rawBody)
            .jsonObject["message"]
            ?.jsonPrimitive
            ?.contentOrNull
            ?.takeIf { it.isNotBlank() }
    }.getOrNull()
}