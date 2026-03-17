# Calculadora de IMC

Este projeto é uma aplicação Android desenvolvida em **Kotlin** para a disciplina de Desenvolvimento Mobile 2. O objetivo principal é calcular o IMC com base no peso e altura informados pelo usuário, classificando o resultado de acordo com as faixas de saúde da OMS.

## Arquitetura e Padrões
O projeto foi estruturado seguindo o padrão arquitetural **MVVM (Model-View-ViewModel)**, garantindo a separação de responsabilidades:

* **Model:** Contém a lógica de negócio (fórmulas de cálculo e regras de classificação).
* **ViewModel:** Gerencia os dados da interface e a lógica de comunicação, utilizando `LiveData`.
* **View:** Interface do usuário (XML) que observa as mudanças no ViewModel.

## Critérios de Classificação
O app utiliza a seguinte tabela para o resultado:

| IMC | Classificação |
| :--- | :--- |
| Abaixo de 18,5 | Abaixo do peso |
| 18,5 a 24,9 | Peso normal |
| 25,0 a 29,9 | Sobrepeso |
| 30,0 a 39,9 | Obesidade |
| Acima de 40,0 | Obesidade grave |

## Como Executar
1. Clone este repositório.
2. Abra o projeto no **Android Studio**.
3. Aguarde a sincronização do Gradle.
4. Execute em um emulador ou dispositivo físico (Min SDK: 24).
