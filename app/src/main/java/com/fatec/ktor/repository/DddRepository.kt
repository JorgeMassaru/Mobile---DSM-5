package com.fatec.ktor.repository

import com.fatec.ktor.data.model.Ddd
import com.fatec.ktor.network.ApiCallHandler
import com.fatec.ktor.network.ApiResult
import com.fatec.ktor.network.KtorClient
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class DddRepository {
    private val client: HttpClient = KtorClient.client

    suspend fun getDdd(ddd:String): ApiResult<List<Ddd>> {
        return ApiCallHandler.safeApiCall {
            client.get("https://brasilapi.com.br/api/ddd/v1/${ddd}")
        }
    }
}