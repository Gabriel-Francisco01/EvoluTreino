package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.RegistroTreino
import com.example.evolutreino.util.CalculosTreino
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun TelaHistorico(
    exercicio: Exercicio,
    registros: List<RegistroTreino>,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit,
    onRegistrarTreino: () -> Unit,
    onEditarRegistro: (RegistroTreino) -> Unit,
    onExcluirRegistro: (Int) -> Unit
) {
    var registroParaExcluir by remember {
        mutableStateOf<RegistroTreino?>(null)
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
            text = exercicio.nome,
            style = MaterialTheme.typography.headlineMedium
        )

        Button(
            onClick = onRegistrarTreino,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Registrar treino")
        }

        if (registros.isEmpty()) {
            Text("Nenhum registro de treino cadastrado.")
        } else {
            val atual = registros.first()
            val anterior = registros.getOrNull(1)

            val volume = CalculosTreino.calcularVolume(atual)

            val evolucaoCarga =
                CalculosTreino.calcularEvolucaoCarga(atual, anterior)

            val evolucaoVolume =
                CalculosTreino.calcularEvolucaoVolume(atual, anterior)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Último desempenho",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text("Última carga: ${atual.carga} kg")
                    Text("Último volume: $volume kg")

                    Text(
                        "Evolução da carga: " +
                                formatarEvolucao(evolucaoCarga)
                    )

                    Text(
                        "Evolução do volume: " +
                                formatarEvolucao(evolucaoVolume)
                    )
                }
            }

            Text(
                text = "Histórico de treinos",
                style = MaterialTheme.typography.titleLarge
            )

            registros.forEach { registro ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("Data: ${formatarData(registro.data)}")
                        Text("Carga: ${registro.carga} kg")
                        Text("Séries: ${registro.series}")
                        Text("Repetições: ${registro.repeticoes}")

                        Text(
                            "Volume: " +
                                    CalculosTreino.calcularVolume(registro) +
                                    " kg"
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            TextButton(
                                onClick = {
                                    onEditarRegistro(registro)
                                }
                            ) {
                                Text("Editar")
                            }

                            TextButton(
                                onClick = {
                                    registroParaExcluir = registro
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

    registroParaExcluir?.let { registro ->
        AlertDialog(
            onDismissRequest = {
                registroParaExcluir = null
            },
            title = {
                Text("Excluir registro?")
            },
            text = {
                Text("Deseja excluir este registro de treino?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onExcluirRegistro(registro.id)
                        registroParaExcluir = null
                    }
                ) {
                    Text("Excluir")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        registroParaExcluir = null
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}

private fun formatarData(data: Long): String {
    val formato = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    )

    return formato.format(Date(data))
}

private fun formatarEvolucao(valor: Double?): String {
    if (valor == null) {
        return "Sem comparação disponível"
    }

    return "%+.1f%%".format(valor)
}