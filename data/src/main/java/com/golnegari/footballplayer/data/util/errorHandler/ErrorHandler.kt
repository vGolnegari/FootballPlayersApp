package com.golnegari.footballplayer.data.util.errorHandler

import com.golnegari.footballplayer.domain.basemodel.base.DataResult
import okhttp3.ResponseBody


interface ErrorHandler {
    fun handleError(throwable: Throwable): com.golnegari.footballplayer.domain.basemodel.base.DataResult.Error
}