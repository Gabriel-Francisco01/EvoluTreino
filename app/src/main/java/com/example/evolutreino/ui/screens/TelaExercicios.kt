package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.GrupoMuscular

@Composable
fun TelaExercicios(
    grupo: GrupoMuscular,
    exercicios: List<Exercicio>,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit,
    onCadastrarExercicio: () -> Unit,
    onExercicioSelecionado: (Exercicio) -> Unit,
    onEditarExercicio: (Exercicio) -> Unit,
    onExcluirExercicio: (Int) -> Unit
) {
    var exercicioParaExcluir by remember {
        mutableStateOf<Exercicio?>(null)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onVoltar) {
            Text("Voltar")
        }

        Text(
            text = grupo.nome,
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onCadastrarExercicio,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Cadastrar exercício")
        }

        if (exercicios.isEmpty()) {
            Text("Nenhum exercício cadastrado.")
        } else {
            exercicios.forEach { exercicio ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Button(
                            onClick = {
                                onExercicioSelecionado(exercicio)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(exercicio.nome)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = {
                                    onEditarExercicio(exercicio)
                                }
                            ) {
                                Text("Editar")
                            }

                            TextButton(
                                onClick = {
                                    exercicioParaExcluir = exercicio
                                }
                            ) {
                                Text("Excluir")
                            }
                        }
                    }
                }
            }
        }
    }

    exercicioParaExcluir?.let { exercicio ->
        AlertDialog(
            onDismissRequest = {
                exercicioParaExcluir = null
            },
            title = {
                Text("Excluir exercício?")
            },
            text = {
                Text(
                    "Deseja excluir ${exercicio.nome}? " +
                            "Todos os seus registros de treino " +
                            "também serão excluídos."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onExcluirExercicio(exercicio.id)
                        exercicioParaExcluir = null
                    }
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        exercicioParaExcluir = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}