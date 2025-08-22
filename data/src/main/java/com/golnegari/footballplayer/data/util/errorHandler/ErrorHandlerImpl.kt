package com.golnegari.footballplayer.data.util.errorHandler

import android.util.MalformedJsonException
import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import okhttp3.ResponseBody
import retrofit2.HttpException
import java.io.IOException
import java.io.InterruptedIOException
import java.net.SocketException
import java.net.SocketTimeoutException
import javax.inject.Inject


class ErrorHandlerImpl @Inject constructor() : ErrorHandler {

    override fun handleError(throwable: Throwable): com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error {
        return when (throwable) {
            is SocketTimeoutException, is IOException, is SocketException, is InterruptedIOException -> {
                com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error.InternalError
            }

            is MalformedJsonException -> {
                com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error.InvalidJsonResponse
            }

            is HttpException -> {
                com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error.NetworkError
            }

            else -> {
                com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error.UnknownError
            }
        }
    }
}