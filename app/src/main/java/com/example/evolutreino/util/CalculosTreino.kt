package com.example.evolutreino.util

import com.example.evolutreino.data.entity.RegistroTreino
object CalculosTreino {
    fun calcularVolume(registro: RegistroTreino): Double {
        return registro.carga * registro.series * registro.repeticoes
    }

    fun calcularEvolucaoCarga(atual: RegistroTreino, anterior: RegistroTreino?): Double? {
        if (anterior == null) return null

        return calcularEvolucaoPercentual(
            atual.carga,
            anterior.carga
        )
    }

    fun calcularEvolucaoVolume(atual: RegistroTreino, anterior: RegistroTreino?): Double? {
        if (anterior == null) return null

        return calcularEvolucaoPercentual(
            calcularVolume(atual),
            calcularVolume(anterior)
        )
    }

    private fun calcularEvolucaoPercentual(atual: Double, anterior: Double): Double? {
        if (anterior == 0.0) return null

        return ((atual - anterior) / anterior) * 100
    }
}