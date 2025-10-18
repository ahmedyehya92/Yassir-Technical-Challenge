package com.yahya.yassirtechnicalchallenge.domain.extensions

import com.yahya.yassirtechnicalchallenge.domain.base.ValidationResult
import com.yahya.yassirtechnicalchallenge.data.network.ErrorEntity

interface ValidationExtension {
    fun <E> validationErrorStrResource(validationResult: ValidationResult<*, E>): String?
    fun errorEntityStrResource(errorEntity: ErrorEntity?): String?

}