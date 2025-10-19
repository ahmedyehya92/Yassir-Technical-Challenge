package com.yahya.yassirtechnicalchallenge.utils

import android.content.Context
import com.yahya.yassirtechnicalchallenge.R
import com.yahya.yassirtechnicalchallenge.data.network.ErrorEntity
import com.yahya.yassirtechnicalchallenge.domain.base.ValidationResult
import com.yahya.yassirtechnicalchallenge.domain.extensions.ErrorResourceProvider
import com.yahya.yassirtechnicalchallenge.domain.features.characters_list.SearchCharacterError
import javax.inject.Inject

class AndroidErrorResourceProvider @Inject constructor(private val applicationContext: Context) :
    ErrorResourceProvider {
    override fun <E> getErrorString(validationResult: ValidationResult<*, E>): String? {
        if (validationResult is ValidationResult.Error) {
            val errorList = validationResult.error
            for (error in errorList) {
                val errorMessageRes = getErrorMessage(error)

                if (errorMessageRes != null) {
                    return errorMessageRes
                }
            }
        } else if (validationResult is ValidationResult.ValidationError) {
            val error = validationResult.error
            return getErrorMessage(error)
        }
        return null
    }

    private fun <E> getErrorMessage(error: E): String? {
        val errorMessageRes = when (error) {
            is SearchCharacterError -> {
                when (error) {
                    SearchCharacterError.LongQuery  ->
                        applicationContext.getString(R.string.long_search_query)
                    else -> null
                }
            }

            else -> null
        }
        return errorMessageRes
    }

    override fun getErrorString(errorEntity: ErrorEntity?): String? {
        return when (errorEntity) {
            is ErrorEntity.ApiError.InternetConnection -> {
                applicationContext.getString(R.string.no_internet_connection)
            }

            is ErrorEntity.ApiError.Network -> {
                applicationContext.getString(R.string.network_error)
            }

            is ErrorEntity.ApiError.TimeOutNetwork -> {
                applicationContext.getString(R.string.timeout_exceeded)
            }

            is ErrorEntity.ApiError.AccessDenied -> {
                //baseViewModel.refreshToken()
                null
            }

            is ErrorEntity.ApiError.BadHttpResponseNetwork -> {
                errorEntity.error.run {
                    errorEntity.errorMessage
                        ?: applicationContext.getString(R.string.error_occurred)
                }
            }

            is ErrorEntity.ApiError.ServerErrorResponse -> {
                errorEntity.error.run {
                    errors ?: applicationContext.getString(R.string.error_occurred)
                }
            }

            else -> {
                applicationContext.getString(R.string.error_occurred)
            }
        }
    }

}