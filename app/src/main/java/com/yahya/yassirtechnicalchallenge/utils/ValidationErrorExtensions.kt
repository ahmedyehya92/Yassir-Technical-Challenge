package com.yahya.yassirtechnicalchallenge.utils


import com.yahya.yassirtechnicalchallenge.domain.base.IValidationError
import com.yahya.yassirtechnicalchallenge.domain.base.ValidationResult
import com.yahya.yassirtechnicalchallenge.domain.extensions.ErrorResourceProvider

fun IValidationError?.toErrorMessage(errorProvider: ErrorResourceProvider): String {
    return if (this != null) {
        errorProvider.getErrorString(
            ValidationResult.ValidationError(
                this
            )
        ) ?: ""
    } else ""
}