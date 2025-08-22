package com.golnegari.footballplayer.data.util

import android.util.Log
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import com.golnegari.footballplayer.data.util.errorHandler.ErrorHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import retrofit2.Response
import javax.inject.Inject

class RequestWrapper @Inject constructor(private val errorHandler: ErrorHandler) {

    fun <T, V> apiWrapper(
        apiRequest: suspend () -> Response<T>?,
        mapper: (T) -> V,
        action: suspend (V) -> Unit = {},
    ): Flow<com.golnegari.footballplayer.domain.basemodel.base.DataResult<V>> =
        flow {
            emit(com.golnegari.footballplayer.domain.basemodel.base.DataResult.Loading)
            try {
                val response = apiRequest()
                if (response?.isSuccessful == true) {
                    val entity = mapper(response.body()!!)
                    action(entity)
                    emit(
                        com.golnegari.footballplayer.domain.basemodel.base.DataResult.Success(
                            data = entity,
                        )
                    )
                } else {
                    throw HttpException(response)
                }

//                if (response?.isSuccessful == true) {
//                } else {
//                    emit(errorHandler.handleError(throwable = response.body())
//                    if (error.statusCode == HTTP_UNAUTHORIZED || error.statusCode == HTTP_FORBIDDEN) {
//                        emit(DataResult.KickedOut)
//                    } else {
//                        emit(DataResult.Error(error = error))
//                    }
//                }
            } catch (ex: Throwable) {
                Log.d("MockFitInterceptor","wrapper ==> $ex")
                emit(errorHandler.handleError(throwable = ex))
            }
        }
            .flowOn(Dispatchers.IO)
}