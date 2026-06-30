package com.gianfranco.appfrontend.data.repository

import retrofit2.Response

class RepositoryException(message: String) : Exception(message)

fun <T> Response<T>.requireBodyOrError(actionName: String): T {
    if (!isSuccessful) {
        throw RepositoryException("$actionName fallo: HTTP ${code()}")
    }
    return body() ?: throw RepositoryException("$actionName no devolvio datos")
}

fun Unit?.requireSuccess(response: Response<Unit>, actionName: String) {
    if (!response.isSuccessful) {
        throw RepositoryException("$actionName fallo: HTTP ${response.code()}")
    }
}

fun Throwable.toUserMessage(): String =
    message?.takeIf { it.isNotBlank() } ?: "Error de conexion"
