package com.irsc.kotlinnativedemo.core.domain

sealed interface DataState<out D, out E: DataError> {
    data class Success<out D>(val data: D): DataState<D, Nothing>
    data class Error<out E: DataError>(val error: E, val message: String? = null):
        DataState<Nothing, E>
}

inline fun <T, E: DataError, R> DataState<T, E>.map(map: (T) -> R): DataState<R, E> {
    return when(this) {
        is DataState.Error -> DataState.Error(error = error, message = message)
        is DataState.Success -> DataState.Success(map(data))
    }
}

fun <T, E: DataError> DataState<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map {  }
}

inline fun <T, E: DataError> DataState<T, E>.onSuccess(action: (T) -> Unit): DataState<T, E> {
    return when(this) {
        is DataState.Error -> this
        is DataState.Success -> {
            action(data)
            this
        }
    }
}
inline fun <T, E: DataError> DataState<T, E>.onError(action: (E, String?) -> Unit): DataState<T, E> {
    return when(this) {
        is DataState.Error -> {
            action(error, message)
            this
        }
        is DataState.Success -> this
    }
}

typealias EmptyResult<E> = DataState<Unit, E>