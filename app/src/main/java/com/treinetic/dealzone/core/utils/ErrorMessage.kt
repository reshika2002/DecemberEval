package com.treinetic.dealzone.core.utils

import retrofit2.HttpException
import java.io.IOException

fun Throwable.toErrorMessage(): String {
    return when (this) {
        is IOException -> "No internet connection. Please check your connection and try again."
        is HttpException -> "Server error (${code()}). Please try again later."
        else -> message ?: "Something went wrong. Please try again."
    }
}
