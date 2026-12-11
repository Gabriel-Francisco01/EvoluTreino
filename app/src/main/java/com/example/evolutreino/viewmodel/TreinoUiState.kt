package com.example.evolutreino.viewmodel

import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.RegistroTreino

data class TreinoUiState(
    val exercicios: List<Exercicio> = listOf(),
    val registros: List<RegistroTreino> = listOf(),
    val exercicioSelecionado: Exercicio? = null
)