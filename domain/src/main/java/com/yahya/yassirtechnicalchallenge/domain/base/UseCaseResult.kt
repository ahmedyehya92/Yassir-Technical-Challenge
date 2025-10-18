package com.yahya.yassirtechnicalchallenge.domain.base

sealed class ValidationResult<out T, out E> {
    data class Success<T>(val data: T) : ValidationResult<T, Nothing>()
    data class Error<E>(val error: List<E>) : ValidationResult<Nothing, E>()
    data class ValidationError<E>(val error: E) : ValidationResult<Nothing, E>()
}


sealed class UseCaseResult<out T> {
    data class Success<T>(val data: T) : UseCaseResult<T>()
    data class ValidationError(val validationError: IValidationError?) : UseCaseResult<Nothing>()
}
