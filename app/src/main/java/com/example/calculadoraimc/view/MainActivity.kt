package com.example.calculadoraimc.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.calculadoraimc.databinding.ActivityMainBinding
import com.example.calculadoraimc.viewmodel.IMCViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: IMCViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(IMCViewModel::class.java)

        viewModel.resultado.observe(this) { novoResultado ->
            binding.txtResultado.text = novoResultado
        }

        binding.btnCalcular.setOnClickListener {
            val peso = binding.editPeso.text.toString()
            val altura = binding.editAltura.text.toString()

            viewModel.calcular(peso, altura)
        }
    }
}