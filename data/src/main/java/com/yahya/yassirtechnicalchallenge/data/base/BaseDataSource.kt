package com.yahya.yassirtechnicalchallenge.data.base

import android.util.Log

import com.yahya.yassirtechnicalchallenge.data.network.ErrorEntity
import com.yahya.yassirtechnicalchallenge.data.network.ErrorHandlerImpl
import retrofit2.Response

abstract class BaseDataSource(
    private val errorHandler: ErrorHandlerImpl
) {
    protected suspend fun <T> getResultRemoteAPI(call: suspend () -> Response<T>): Resource<T> {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                return if (body != null)
                    Resource.Success(body)
                else
                    Resource.Failed()
            }

            return error(errorHandler.getErrorResponseServer(response.errorBody(), response.code()))

        } catch (e: Exception) {
            return error(errorHandler.getError(e))
        }
    }

    protected suspend fun <T> getResultRemote(call: suspend () -> Response<T>): Resource<T> {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                return if (body != null) {
                    Resource.Success(body)
                } else
                    Resource.Failed()
            }

            return error(errorHandler.getErrorResponseServer(response.errorBody(), response.code()))

        } catch (e: Exception) {
            Log.e("TAG", "ResultRemoteException->${e}")
            return error(errorHandler.getError(e))
        }
    }

    protected suspend fun <M, T> getResultRemote(
        transform: (T) -> M,
        call: suspend () -> Response<T>
    ): Resource<M> {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                return if (body != null) {
                    Log.e("TAG", "ResultRemoteResponse->${transform(body)}")
                    Resource.Success(transform(body))
                } else
                    Resource.Failed()
            }

            return error(errorHandler.getErrorResponseServer(response.errorBody(), response.code()))

        } catch (e: Exception) {
            Log.e("TAG", "ResultRemoteException->${e}")
            return error(errorHandler.getError(e))
        }
    }

    // TODO for DB Daos
    /*protected suspend fun <M, T> getResultDao(
        mapper: Mapper<T, M>,
        call: suspend () -> T
    ): Resource<M> {
        return try {
            val result = call()
            Log.e("TAG", "DaoSuccess-> ${result}")
            Resource.Success(mapper.map(result))
        } catch (e: Exception) {
            Log.e("TAG", "DaoException->${e.message}")
            Resource.Failed()
        }
    }*/

    protected suspend fun <T> getResultDao(
        call: suspend () -> T
    ): Resource<T> {
        return try {
            val result = call()
            Log.e("TAG", "DaoSuccess-> ${result}")
            Resource.Success(result)
        } catch (e: Exception) {
            Log.e("TAG", "DaoException->${e.message}")
            Resource.Failed()
        }
    }

    private fun <T> error(
        error: ErrorEntity? = null
    ): Resource<T> {
        return Resource.Error(error)
    }
}