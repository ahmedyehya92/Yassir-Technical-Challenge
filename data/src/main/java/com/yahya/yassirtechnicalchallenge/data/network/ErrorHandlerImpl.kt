package com.yahya.yassirtechnicalchallenge.data.network

import android.database.StaleDataException
import android.database.sqlite.SQLiteConstraintException
import android.database.sqlite.SQLiteException
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import com.yahya.yassirtechnicalchallenge.data.base.ErrorHandler
import okhttp3.ResponseBody
import retrofit2.HttpException
import java.io.FileNotFoundException
import java.io.IOException
import java.io.Reader
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeoutException

class ErrorHandlerImpl() : ErrorHandler {

    override fun getError(throwable: Throwable): ErrorEntity {
        return when (throwable) {
            is TimeoutException, is SocketTimeoutException -> ErrorEntity.ApiError.TimeOutNetwork(
                ""
            )

            is IllegalArgumentException -> ErrorEntity.ApiError.BadRequestNetwork(
                ""
            )

            is JsonSyntaxException -> ErrorEntity.ApiError.BadResponseNetwork(
                ""
            )

            is IOException -> ErrorEntity.ApiError.Network(
                ""
            )

            is HttpException -> {
                when (throwable.code()) {
                    // no cache found in case of no network, thrown by retrofit -> treated as network error
//                    DataConstants.Network.HttpStatusCode.UNSATISFIABLE_REQUEST -> ErrorEntity.Network

                    // not found
                    HttpURLConnection.HTTP_NOT_FOUND -> ErrorEntity.ApiError.NotFound("")

                    // access denied
                    HttpURLConnection.HTTP_INTERNAL_ERROR -> ErrorEntity.ApiError.ServiceUnavailable(
                        ""
                    )

                    // unavailable service
                    HttpURLConnection.HTTP_UNAVAILABLE -> ErrorEntity.ApiError.ServiceUnavailable("")

                    // access denied
                    HttpURLConnection.HTTP_FORBIDDEN -> ErrorEntity.ApiError.AccessDenied("")

                    // unavailable service
                    HttpURLConnection.HTTP_UNAUTHORIZED -> ErrorEntity.ApiError.AccessDenied("")

                    // all the others will be treated as unknown error
                    else -> ErrorEntity.ApiError.Unknown("")
                }
            }

            is FileNotFoundException -> ErrorEntity.FileError.NotFound("")
            is SQLiteConstraintException -> ErrorEntity.DatabaseError.Unknown("")
            is SQLiteException -> ErrorEntity.DatabaseError.Unknown("")
            is StaleDataException -> ErrorEntity.DatabaseError.Unknown("")
            else -> ErrorEntity.ApiError.Unknown("")
        }
    }


    override fun getErrorResponseServer(errorBody: ResponseBody?, errorCode: Int): ErrorEntity {
        return when (errorCode) {
            HttpURLConnection.HTTP_UNAUTHORIZED ->
                ErrorEntity.ApiError.AccessDenied(
                    ""
//                    context.getString(R.string.un_authorized)
                )

            else -> {
                val gson = Gson()

                val type = object : TypeToken<ErrorResponse?>() {}.type
                val errorResponse: ErrorResponse? =
                    gson.fromJson(errorBody?.charStream(), type)
                if (errorResponse != null) {
                    ErrorEntity.ApiError.ServerErrorResponse(errorResponse)
                } else
                    ErrorEntity.ApiError.ServerErrorResponse(
                        getErrorResponseServer(errorBody?.charStream())
                    )
            }
        }
    }

    private fun getErrorResponseServer(charStream: Reader?): ErrorResponse {
        val gson = Gson()

        val errorMessage = gson.fromJson(charStream, String::class.java)

        return ErrorResponse(
            error = errorMessage,
        ).apply {
            errors = errorMessage
        }
    }

}