package com.ucb.app.crypto.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CryptoDto(
    val id: String,
    val symbol: String,
    val name: String,
    val image: String,
    @SerialName("current_price") val currentPrice: Double? = 0.0,
    @SerialName("market_cap_rank") val marketCapRank: Int? = 0,
    @SerialName("high_24h") val high24h: Double? = 0.0,
    @SerialName("low_24h") val low24h: Double? = 0.0,
    @SerialName("price_change_percentage_24h") val priceChangePercentage24h: Double? = 0.0
)