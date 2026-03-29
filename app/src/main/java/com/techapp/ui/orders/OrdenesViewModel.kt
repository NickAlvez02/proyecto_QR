package com.techapp.ui.orders

import android.content.Context
import androidx.lifecycle.*
import com.techapp.api.RetrofitClient
import com.techapp.models.OrdenServicio
import com.techapp.utils.Resource
import com.techapp.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class OrdenesViewModel(private val context: Context) : ViewModel() {

    private val sessionManager = SessionManager(context)
    private val api = RetrofitClient.apiService

    private val _ordenesState = MutableLiveData<Resource<List<OrdenServicio>>>()
    val ordenesState: LiveData<Resource<List<OrdenServicio>>> = _ordenesState

    fun loadOrdenes() {
        viewModelScope.launch {
            _ordenesState.value = Resource.Loading()
            try {
                val token = sessionManager.token.first() ?: return@launch
                val response = api.getOrdenes("Bearer $token")
                if (response.isSuccessful && response.body()?.success == true) {
                    _ordenesState.value = Resource.Success(response.body()?.ordenes ?: emptyList())
                } else {
                    _ordenesState.value = Resource.Error("Error al obtener órdenes")
                }
            } catch (e: Exception) {
                _ordenesState.value = Resource.Error("Sin conexión: ${e.localizedMessage}")
            }
        }
    }
}

class OrdenesViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T = OrdenesViewModel(context) as T
}
