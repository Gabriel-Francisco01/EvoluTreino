package com.example.evolutreino.data.repository

import com.example.evolutreino.data.dao.ExercicioDao
import com.example.evolutreino.data.dao.RegistroTreinoDao
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.RegistroTreino

class TreinoRepository(
    private val exercicioDao: ExercicioDao,
    private val registroTreinoDao: RegistroTreinoDao
) {
    // Operações relacionadas aos exercícios
    val allExercicios = exercicioDao.getAllExercicios()

    fun getExerciciosPorGrupo(grupo: String) =
        exercicioDao.getExerciciosPorGrupo(grupo)

    fun getExercicioPorId(id: Int) =
        exercicioDao.getExercicioPorId(id)

    suspend fun insertExercicio(exercicio: Exercicio) {
        exercicioDao.insert(exercicio)
    }

    suspend fun updateExercicio(exercicio: Exercicio) {
        exercicioDao.update(exercicio)
    }

    suspend fun deleteExercicio(id: Int) {
        exercicioDao.deleteById(id)
    }

    // Operações relacionadas aos registros de treino
    fun getRegistrosPorExercicio(exercicioId: Int) =
        registroTreinoDao.getRegistrosPorExercicio(exercicioId)

    suspend fun insertRegistro(registro: RegistroTreino) {
        registroTreinoDao.insert(registro)
    }

    suspend fun updateRegistro(registro: RegistroTreino) {
        registroTreinoDao.update(registro)
    }

    suspend fun deleteRegistro(id: Int) {
        registroTreinoDao.deleteById(id)
    }
}