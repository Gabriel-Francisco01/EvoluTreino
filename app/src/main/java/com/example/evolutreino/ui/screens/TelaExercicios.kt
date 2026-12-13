package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.evolutreino.R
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
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onVoltar) {
            Text("← Voltar")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_treino),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )

            Text(
                text = grupo.nome,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Gerencie seus exercícios e acompanhe sua evolução.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Button(
            onClick = onCadastrarExercicio,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("+ Cadastrar exercício")
        }

        HorizontalDivider()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Meus exercícios",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "${exercicios.size} exercício(s)",
                style = MaterialTheme.typography.bodySmall
            )
        }

        if (exercicios.isEmpty()) {
            Text(
                text = "Nenhum exercício cadastrado.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            exercicios.forEach { exercicio ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        TextButton(
                            onClick = {
                                onExercicioSelecionado(exercicio)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    painter = painterResource(
                                        R.drawable.ic_treino
                                    ),
                                    contentDescription = null,
                                    modifier = Modifier.size(30.dp)
                                )

                                Column {
                                    Text(
                                        text = exercicio.nome,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    Text(
                                        text = "Ver histórico",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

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
                                Text(
                                    text = "Excluir",
                                    color = MaterialTheme.colorScheme.error
                                )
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
                    Text(
                        text = "Excluir",
                        color = MaterialTheme.colorScheme.error
                    )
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