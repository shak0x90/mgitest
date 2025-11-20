package com.devshakil.mgi.ui.auth

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devshakil.mgi.network.ApiInterfacenew
import com.devshakil.mgi.network.DataBundleLiveData
import com.devshakil.mgi.utils.Utils.callApi
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject
@HiltViewModel
class authViewModel @Inject constructor(
    @ApplicationContext context: Context,
    private val apiInterfacenew: ApiInterfacenew
) : ViewModel() {
    val getLoginLoveData by lazy { DataBundleLiveData() }
    val getLChangePassResponse by lazy { DataBundleLiveData() }
    fun loginData(usser: String, pass: String) = viewModelScope.callApi(
        Dispatchers.IO, getLoginLoveData
    ) {
        apiInterfacenew.login(usser, pass)
    }



}
