package com.example.controleinvestimentos.model


    data class Investimento (
        val type: String,            // "acao" | "fii" | "tesouro"...
        val ticker: String,          // PETR4, HGLG11, etc.
        val quantity: Int,        // Quantidade
        val pricePaid: Double,       // Preço de compra (unitário)
        val purchaseDateMillis: String,
        val priceTotal: Double = quantity * pricePaid,       // Preço de compra (unitário)// <<< DATA DE COMPRA (epoch millis)

    )
