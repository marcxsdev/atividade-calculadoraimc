package com.example.calculadoraimc.model

data class CalculoIMC(
    val peso: Double,
    val altura: Double
) {
    fun calcular(): Double {
        return peso / (altura * altura)
    }

    fun obterClassificacao(imc: Double): String {
        return when {
            imc < 18.5 -> "Abaixo do peso"
            imc in 18.5..24.9 -> "Peso normal"
            imc in 25.0..29.9 -> "Sobrepeso"
            imc in 30.0..39.9 -> "Obesidade"
            else -> "Obesidade grave"
        }
    }
}