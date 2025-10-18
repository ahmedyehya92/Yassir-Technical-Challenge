package com.yahya.yassirtechnicalchallenge.domain.base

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