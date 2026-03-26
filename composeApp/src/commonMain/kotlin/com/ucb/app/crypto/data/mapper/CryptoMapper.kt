package com.ucb.app.crypto.data.mapper

import com.ucb.app.crypto.data.dto.CryptoDto
import com.ucb.app.crypto.domain.model.CryptoModel

fun CryptoDto.toDomain(): CryptoModel {
    return CryptoModel(
        id = this.id,
        name = this.name,
        symbol = this.symbol.uppercase(), // It's good practice to uppercase symbols (e.g., "btc" -> "BTC")
        image = this.image,
        price = this.currentPrice ?: 0.0,
        marketCapRank = this.marketCapRank ?: 0,
        priceChange24h = this.priceChangePercentage24h ?: 0.0,
        high24h = this.high24h ?: 0.0,
        low24h = this.low24h ?: 0.0
    )
}