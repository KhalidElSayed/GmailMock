package com.kelsayed.data.remote.handler

import com.kelsayed.core.error.Failure
import com.kelsayed.core.functional.Either
import retrofit2.HttpException
import java.io.IOException

fun Throwable.toEither(): Either<Failure, Nothing> {
    return when(this) {
        is IOException -> Either.Left(Failure.NetworkError(this))
        is HttpException -> Either.Left(Failure.ServerError(code(), message()))
        else -> Either.Left(Failure.UnknownError(this))
    }
}