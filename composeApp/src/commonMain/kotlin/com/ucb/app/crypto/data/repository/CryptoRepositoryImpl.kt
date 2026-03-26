package com.ucb.app.crypto.data.repository

import com.ucb.app.crypto.data.dto.CryptoDto
import com.ucb.app.crypto.data.mapper.toDomain
import com.ucb.app.crypto.domain.model.CryptoModel
import com.ucb.app.crypto.domain.repository.CryptoRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class CryptoRepositoryImpl(
    private val httpClient: HttpClient
) : CryptoRepository {

    override suspend fun getCryptos(): List<CryptoModel> {
        return try {
            val response: List<CryptoDto> = httpClient.get(
                "https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd"
            ).body()

            response.map { it.toDomain() }
        } catch (e: Exception) {
            emptyList()
        }
    }
}