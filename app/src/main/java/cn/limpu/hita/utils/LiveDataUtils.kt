package cn.limpu.hita.utils

import androidx.lifecycle.MutableLiveData

object LiveDataUtils {
    fun <T> getMutableLiveData(data: T? = null): MutableLiveData<T> {
        // Constructor sets the initial value without asserting the main thread.
        return MutableLiveData(data)
    }
}
