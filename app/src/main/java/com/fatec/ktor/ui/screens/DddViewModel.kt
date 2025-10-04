package com.fatec.ktor.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fatec.ktor.network.ApiResult
import com.fatec.ktor.repository.DddRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DddViewModel : ViewModel() {

    private val repository = DddRepository()

    private val _uiState = MutableStateFlow<DddScreenState>(DddScreenState.Idle)

    val uiState:StateFlow<DddScreenState> = _uiState

    fun getDdd(ddd: String) {
        viewModelScope.launch {
            _uiState.value = DddScreenState.Loading
            when (val result = repository.getDdd(ddd)) {
                is ApiResult.Success -> {
                    if (result.data.isNotEmpty()) {
                        _uiState.value = DddScreenState.Success(result.data)
                    } else {
                        _uiState.value = DddScreenState.Error("Nenhum ddd encontrado para o número informado.")
                    }
                }
                is ApiResult.Error.HttpError -> {
                    val errorMessage = when (result.errorBody?.type) {
                        "ddd_range_error" -> result.errorBody.message
                        "ddd_error" -> result.errorBody.message
                        else -> "Erro na comunicação com o servidor (HTTP: ${result.code})"
                    }
                    _uiState.value = DddScreenState.Error(errorMessage ?: "Erro desconhecido na resposta da API.")
                }
                is ApiResult.Error.NetworkError -> {
                    _uiState.value = DddScreenState.Error("Erro de conexão. Verifique sua internet.")
                }
                is ApiResult.Error.UnknownError -> {
                    _uiState.value = DddScreenState.Error("Ocorreu um erro inesperado.")
                }
            }
        }
    }


}