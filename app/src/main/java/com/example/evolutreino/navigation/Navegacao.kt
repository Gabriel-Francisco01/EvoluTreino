package com.example.evolutreino.navigation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.evolutreino.data.entity.GrupoMuscular
import com.example.evolutreino.ui.screens.TelaInicial
import com.example.evolutreino.ui.screens.TelaExercicios
import com.example.evolutreino.viewmodel.TreinoViewModel
import kotlinx.serialization.Serializable
import com.example.evolutreino.ui.screens.TelaCadastroExercicio
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Text
import com.example.evolutreino.ui.screens.TelaHistorico
import com.example.evolutreino.ui.screens.TelaCadastroRegistro

@Serializable
data object RotaInicial : NavKey

@Serializable
data class RotaExercicios(val grupo: String) : NavKey

@Serializable
data class RotaCadastroExercicio(val grupo: String) : NavKey
@Serializable
data class RotaHistorico(val exercicioId: Int) : NavKey

@Serializable
data class RotaCadastroRegistro(val exercicioId: Int) : NavKey

@Serializable
data class RotaEditarExercicio(val exercicioId: Int) : NavKey

@Serializable
data class RotaEditarRegistro(val exercicioId: Int, val registroId: Int) : NavKey

@Composable
fun Navegacao(
    modifier: Modifier = Modifier,
    treinoViewModel: TreinoViewModel = viewModel()
) {
    val backStack = rememberNavBackStack(RotaInicial)
    val uiState by treinoViewModel.uiState.collectAsState()

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { rota ->
            when (rota) {
                is RotaInicial -> NavEntry(rota) {
                    TelaInicial(
                        modifier = modifier,
                        onGrupoSelecionado = { grupo ->
                            backStack.add(
                                RotaExercicios(grupo.name)
                            )
                        }
                    )
                }

                is RotaExercicios -> NavEntry(rota) {
                    val grupo = GrupoMuscular.valueOf(rota.grupo)

                    val exercicios = uiState.exercicios.filter {
                        it.grupoMuscular == grupo.name
                    }

                    TelaExercicios(
                        grupo = grupo,
                        exercicios = exercicios,
                        modifier = modifier,
                        onVoltar = {
                            backStack.removeLastOrNull()
                        },
                        onCadastrarExercicio = {
                            backStack.add(
                                RotaCadastroExercicio(grupo.name)
                            )
                        },
                        onExercicioSelecionado = { exercicio ->
                            backStack.add(
                                RotaHistorico(exercicio.id)
                            )
                        },
                        onEditarExercicio = { exercicio ->
                            backStack.add(
                                RotaEditarExercicio(exercicio.id)
                            )
                        },
                        onExcluirExercicio = { id ->
                            treinoViewModel.excluirExercicio(id)
                        }
                    )
                }

                is RotaCadastroExercicio -> NavEntry(rota) {

                    val grupo = GrupoMuscular.valueOf(rota.grupo)

                    TelaCadastroExercicio(
                        grupo = grupo,
                        modifier = modifier,
                        onVoltar = {
                            backStack.removeLastOrNull()
                        },
                        onSalvar = { nome ->

                            treinoViewModel.inserirExercicio(nome, grupo)

                            backStack.removeLastOrNull()
                        }
                    )
                }

                is RotaHistorico -> NavEntry(rota) {

                    LaunchedEffect(rota.exercicioId) {
                        treinoViewModel.selecionarExercicio(rota.exercicioId)
                    }

                    val exercicio = uiState.exercicioSelecionado

                    if (exercicio != null && exercicio.id == rota.exercicioId) {
                        TelaHistorico(
                            exercicio = exercicio,
                            registros = uiState.registros,
                            modifier = modifier,
                            onVoltar = {
                                backStack.removeLastOrNull()
                            },
                            onRegistrarTreino = {
                                backStack.add(
                                    RotaCadastroRegistro(exercicio.id)
                                )
                            },
                            onEditarRegistro = { registro ->
                                backStack.add(
                                    RotaEditarRegistro(
                                        exercicio.id,
                                        registro.id
                                    )
                                )
                            },
                            onExcluirRegistro = { id ->
                                treinoViewModel.excluirRegistro(id)
                            }
                        )
                    } else {
                        Text(
                            text = "Carregando exercício...",
                            modifier = modifier
                        )
                    }
                }
                is RotaCadastroRegistro -> NavEntry(rota) {

                    val exercicio = uiState.exercicios.firstOrNull {
                        it.id == rota.exercicioId
                    }

                    if (exercicio != null) {
                        TelaCadastroRegistro(
                            nomeExercicio = exercicio.nome,
                            modifier = modifier,
                            onVoltar = {
                                backStack.removeLastOrNull()
                            },
                            onSalvar = { carga, series, repeticoes ->

                                treinoViewModel.inserirRegistro(
                                    exercicioId = rota.exercicioId,
                                    carga = carga,
                                    series = series,
                                    repeticoes = repeticoes
                                )

                                backStack.removeLastOrNull()
                            }
                        )
                    } else {
                        Text(
                            text = "Carregando exercício...",
                            modifier = modifier
                        )
                    }
                }

                is RotaEditarExercicio -> NavEntry(rota) {

                    val exercicio = uiState.exercicios.firstOrNull {
                        it.id == rota.exercicioId
                    }

                    if (exercicio != null) {
                        val grupo = GrupoMuscular.valueOf(
                            exercicio.grupoMuscular
                        )

                        TelaCadastroExercicio(
                            grupo = grupo,
                            modifier = modifier,
                            exercicio = exercicio,
                            onVoltar = {
                                backStack.removeLastOrNull()
                            },
                            onSalvar = { nome ->

                                treinoViewModel.atualizarExercicio(
                                    exercicio.copy(nome = nome)
                                )

                                backStack.removeLastOrNull()
                            }
                        )
                    } else {
                        Text(
                            text = "Exercício indisponível.",
                            modifier = modifier
                        )
                    }
                }

                is RotaEditarRegistro -> NavEntry(rota) {

                    LaunchedEffect(rota.exercicioId) {
                        if (treinoViewModel.uiState.value
                                .exercicioSelecionado?.id != rota.exercicioId
                        ) {
                            treinoViewModel.selecionarExercicio(
                                rota.exercicioId
                            )
                        }
                    }

                    val exercicio = uiState.exercicioSelecionado

                    val registro = uiState.registros.firstOrNull {
                        it.id == rota.registroId &&
                                it.exercicioId == rota.exercicioId
                    }

                    if (exercicio != null &&
                        exercicio.id == rota.exercicioId &&
                        registro != null
                    ) {
                        TelaCadastroRegistro(
                            nomeExercicio = exercicio.nome,
                            modifier = modifier,
                            registro = registro,
                            onVoltar = {
                                backStack.removeLastOrNull()
                            },
                            onSalvar = { carga, series, repeticoes ->

                                treinoViewModel.atualizarRegistro(
                                    registro.copy(
                                        carga = carga,
                                        series = series,
                                        repeticoes = repeticoes
                                    )
                                )

                                backStack.removeLastOrNull()
                            }
                        )
                    } else {
                        Text(
                            text = "Carregando registro...",
                            modifier = modifier
                        )
                    }
                }

                else -> error("Rota desconhecida: $rota")
            }
        }
    )
}