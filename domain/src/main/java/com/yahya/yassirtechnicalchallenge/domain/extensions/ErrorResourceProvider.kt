package com.yahya.yassirtechnicalchallenge.domain.extensions

import com.yahya.yassirtechnicalchallenge.domain.base.ValidationResult
import com.yahya.yassirtechnicalchallenge.data.network.ErrorEntity

interface ErrorResourceProvider {
    fun <E> getErrorString(validationResult: ValidationResult<*, E>): String?
    fun getErrorString(errorEntity: ErrorEntity?): String?
}