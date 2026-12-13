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
import com.example.evolutreino.data.entity.RegistroTreino
import com.example.evolutreino.util.CalculosTreino
import java.text.SimpleDateFormat
import java.text.NumberFormat
import java.util.Date
import java.util.Locale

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
                text = exercicio.nome,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Acompanhe seu desempenho e sua evolução.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Button(
            onClick = onRegistrarTreino,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("+ Registrar treino")
        }

        HorizontalDivider()

        if (registros.isEmpty()) {
            Text(
                text = "Nenhum registro de treino cadastrado.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            val atual = registros.first()
            val anterior = registros.getOrNull(1)

            val volume = CalculosTreino.calcularVolume(atual)

            val evolucaoCarga =
                CalculosTreino.calcularEvolucaoCarga(
                    atual, anterior
                )

            val evolucaoVolume =
                CalculosTreino.calcularEvolucaoVolume(
                    atual, anterior
                )

            Text(
                text = "Último desempenho",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CardDesempenho(
                    titulo = "Última carga",
                    valor = "${formatarNumero(atual.carga)} kg",
                    evolucao = evolucaoCarga,
                    modifier = Modifier.weight(1f)
                )

                CardDesempenho(
                    titulo = "Último volume",
                    valor = "${formatarNumero(volume)} kg",
                    evolucao = evolucaoVolume,
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = "Comparação com o treino anterior.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Histórico de treinos",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${registros.size} registro(s)",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            registros.forEach { registro ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor =
                            MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = formatarData(registro.data),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DadoRegistro(
                                titulo = "Carga",
                                valor = "${formatarNumero(registro.carga)} kg",
                                modifier = Modifier.weight(1f)
                            )

                            DadoRegistro(
                                titulo = "Séries",
                                valor = registro.series.toString(),
                                modifier = Modifier.weight(1f)
                            )

                            DadoRegistro(
                                titulo = "Repetições",
                                valor = registro.repeticoes.toString(),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        val volumeRegistro =
                            CalculosTreino.calcularVolume(registro)

                        Text(
                            text = "Volume total: " +
                                    "${formatarNumero(volumeRegistro)} kg",
                            fontWeight = FontWeight.Medium
                        )

                        HorizontalDivider()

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
                    Text(
                        text = "Excluir",
                        color = MaterialTheme.colorScheme.error
                    )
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

@Composable
private fun CardDesempenho(
    titulo: String,
    valor: String,
    evolucao: Double?,
    modifier: Modifier = Modifier
) {
    val corEvolucao = when {
        evolucao == null ->
            MaterialTheme.colorScheme.onSurfaceVariant

        evolucao > 0 ->
            MaterialTheme.colorScheme.primary

        evolucao < 0 ->
            MaterialTheme.colorScheme.error

        else ->
            MaterialTheme.colorScheme.onSurfaceVariant
    }

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = valor,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = formatarEvolucao(evolucao),
                color = corEvolucao,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun DadoRegistro(
    titulo: String,
    valor: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = valor,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun formatarData(data: Long): String {
    return SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    ).format(Date(data))
}

private fun formatarNumero(valor: Double): String {
    val formato = NumberFormat.getNumberInstance(
        Locale.getDefault()
    )

    formato.maximumFractionDigits = 2

    return formato.format(valor)
}

private fun formatarEvolucao(valor: Double?): String {
    return when {
        valor == null -> "Sem comparação"

        valor > 0 -> "↑ " + String.format(
            Locale.getDefault(), "%+.1f%%", valor
        )

        valor < 0 -> "↓ " + String.format(
            Locale.getDefault(), "%.1f%%", valor
        )

        else -> "Sem alteração"
    }
}