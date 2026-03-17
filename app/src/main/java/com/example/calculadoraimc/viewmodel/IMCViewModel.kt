package com.example.calculadoraimc.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculadoraimc.model.CalculoIMC

class IMCViewModel : ViewModel() {

    val resultado = MutableLiveData<String>()

    fun calcular(pesoStr: String, alturaStr: String) {
        val peso = pesoStr.toDoubleOrNull()
        val altura = alturaStr.toDoubleOrNull()

        if (peso != null && altura != null && altura > 0) {
            val model = CalculoIMC(peso, altura)
            val imc = model.calcular()
            val classificacao = model.obterClassificacao(imc)
            val imcFormatado = String.format("%.2f", imc)

            resultado.value = "Seu IMC é: $imcFormatado\nClassificação: $classificacao"
        } else {
            resultado.value = "Por favor, insira valores válidos!"
        }
    }
}