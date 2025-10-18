package com.yahya.yassirtechnicalchallenge.data.base

import com.yahya.yassirtechnicalchallenge.data.network.ErrorEntity
import okhttp3.ResponseBody

interface ErrorHandler {
    fun getError(throwable: Throwable): ErrorEntity

    fun getErrorResponseServer(errorBody: ResponseBody?, errorCode: Int): ErrorEntity

    //fun <T> getErrorResponseServer(baseResponse: BaseResponse<T>): ErrorEntity
}