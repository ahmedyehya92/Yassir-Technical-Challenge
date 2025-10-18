package com.ecomcorex.client.domain.common

import com.yahya.yassirtechnicalchallenge.domain.extensions.ValidationExtension


interface IValidationError {
}

fun getValidationError(validationError: IValidationError?, validationExtension: ValidationExtension): String {
    return if (validationError != null) {
        validationExtension.validationErrorStrResource(
            ValidationResult.ValidationError(
                validationError
            )
        ) ?: ""
    } else ""
}