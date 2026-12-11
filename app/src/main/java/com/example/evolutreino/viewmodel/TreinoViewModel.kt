package com.example.evolutreino.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.evolutreino.data.database.EvoluTreinoDatabase
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.GrupoMuscular
import com.example.evolutreino.data.repository.TreinoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.example.evolutreino.data.entity.RegistroTreino
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.combine

class TreinoViewModel(application: Application) :
    AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(TreinoUiState())
    val uiState = _uiState.asStateFlow()
    private val repository: TreinoRepository
    private var registrosJob: Job? = null
    init {
        val db = Room.databaseBuilder(
            application.applicationContext,
            EvoluTreinoDatabase::class.java,
            "evolutreino_database"
        ).build()
        repository = TreinoRepository(
            db.exercicioDao(),
            db.registroTreinoDao()
        )
        viewModelScope.launch {
            repository.allExercicios.collect { listaDB ->
                _uiState.update {
                    it.copy(exercicios = listaDB)
                }
            }
        }
    }

    fun inserirExercicio(nome: String, grupo: GrupoMuscular) {
        if (nome.isBlank()) return
        viewModelScope.launch {
            repository.insertExercicio(
                Exercicio(
                    nome = nome.trim(),
                    grupoMuscular = grupo.name
                )
            )
        }
    }

    fun atualizarExercicio(exercicio: Exercicio) {
        if (exercicio.nome.isBlank()) return
        viewModelScope.launch {
            repository.updateExercicio(exercicio)
        }
    }

    fun excluirExercicio(id: Int) {
        viewModelScope.launch {
            repository.deleteExercicio(id)
        }
    }

    fun selecionarExercicio(id: Int) {
        registrosJob?.cancel()
        _uiState.update {
            it.copy(
                exercicioSelecionado = null,
                registros = emptyList()
            )
        }

        registrosJob = viewModelScope.launch {
            combine(
                repository.getExercicioPorId(id),
                repository.getRegistrosPorExercicio(id)
            ) { exercicio, registros ->
                Pair(exercicio, registros)
            }.collect { (exercicio, registros) ->
                _uiState.update {
                    it.copy(
                        exercicioSelecionado = exercicio,
                        registros = if (exercicio != null)
                            registros else emptyList()
                    )
                }
            }
        }
    }

    fun getExerciciosPorGrupo(grupo: GrupoMuscular): List<Exercicio> {
        return uiState.value.exercicios.filter {
            it.grupoMuscular == grupo.name
        }
    }

    fun inserirRegistro(exercicioId: Int, carga: Double, series: Int, repeticoes: Int) {
        if (!carga.isFinite() || carga < 0 ||
            series <= 0 || repeticoes <= 0) return
        viewModelScope.launch {
            repository.insertRegistro(
                RegistroTreino(
                    exercicioId = exercicioId,
                    carga = carga,
                    series = series,
                    repeticoes = repeticoes
                )
            )
        }
    }

    fun atualizarRegistro(registro: RegistroTreino) {
        if (!registro.carga.isFinite() || registro.carga < 0 ||
            registro.series <= 0 ||
            registro.repeticoes <= 0) return

        viewModelScope.launch {
            repository.updateRegistro(registro)
        }
    }

    fun excluirRegistro(id: Int) {
        viewModelScope.launch {
            repository.deleteRegistro(id)
        }
    }
}