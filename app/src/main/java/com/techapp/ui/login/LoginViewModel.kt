package com.techapp.ui.login

import android.content.Context
import androidx.lifecycle.*
import com.techapp.api.RetrofitClient
import com.techapp.models.LoginRequest
import com.techapp.utils.Resource
import com.techapp.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class LoginViewModel(private val context: Context) : ViewModel() {

    private val sessionManager = SessionManager(context)
    private val api = RetrofitClient.apiService

    private val _loginState = MutableLiveData<Resource<Unit>>()
    val loginState: LiveData<Resource<Unit>> = _loginState

    fun checkSession(callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val token = sessionManager.token.first()
            callback(!token.isNullOrEmpty())
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginState.value = Resource.Loading()
            try {
                // Ahora usamos email en lugar de usuario para coincidir con tu Laravel
                val response = api.login(LoginRequest(email, password))
                if (response.isSuccessful && response.body()?.token != null) {
                    val body = response.body()!!
                    sessionManager.saveSession(
                        token = body.token!!,
                        id = body.user!!.id,
                        nombre = body.user.nombre ?: "Técnico",
                        usuario = body.user.email // Guardamos el email como identificador
                    )
                    _loginState.value = Resource.Success(Unit)
                } else {
                    val msg = response.body()?.message ?: "Credenciales incorrectas"
                    _loginState.value = Resource.Error(msg)
                }
            } catch (e: Exception) {
                _loginState.value = Resource.Error("Error: ${e.localizedMessage}")
            }
        }
    }
}

class LoginViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(context) as T
    }
}
