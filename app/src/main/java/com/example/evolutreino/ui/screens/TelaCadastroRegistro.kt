package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.evolutreino.R
import com.example.evolutreino.data.entity.RegistroTreino

@Composable
fun TelaCadastroRegistro(
    nomeExercicio: String,
    modifier: Modifier = Modifier,
    registro: RegistroTreino? = null,
    onVoltar: () -> Unit,
    onSalvar: (Double, Int, Int) -> Unit
) {
    var carga by rememberSaveable(registro?.id) {
        mutableStateOf(registro?.carga?.toString() ?: "")
    }

    var series by rememberSaveable(registro?.id) {
        mutableStateOf(registro?.series?.toString() ?: "")
    }

    var repeticoes by rememberSaveable(registro?.id) {
        mutableStateOf(registro?.repeticoes?.toString() ?: "")
    }

    val cargaValor = carga.replace(",", ".").toDoubleOrNull()
    val seriesValor = series.toIntOrNull()
    val repeticoesValor = repeticoes.toIntOrNull()

    val dadosValidos =
        cargaValor != null &&
                cargaValor.isFinite() &&
                cargaValor >= 0 &&
                seriesValor != null &&
                seriesValor > 0 &&
                repeticoesValor != null &&
                repeticoesValor > 0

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

        Icon(
            painter = painterResource(R.drawable.ic_treino),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )

        Text(
            text = if (registro == null)
                "Registrar treino"
            else
                "Editar registro",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = if (registro == null)
                "Registre seu desempenho."
            else
                "Atualize os dados do treino.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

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
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Exercício",
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = nomeExercicio,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "Dados do treino",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = carga,
            onValueChange = { carga = it },
            label = { Text("Carga (kg)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = series,
            onValueChange = { series = it },
            label = { Text("Séries") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        OutlinedTextField(
            value = repeticoes,
            onValueChange = { repeticoes = it },
            label = { Text("Repetições por série") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Button(
            onClick = {
                if (
                    dadosValidos &&
                    cargaValor != null &&
                    seriesValor != null &&
                    repeticoesValor != null
                ) {
                    onSalvar(
                        cargaValor,
                        seriesValor,
                        repeticoesValor
                    )
                }
            },
            enabled = dadosValidos,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                if (registro == null)
                    "Salvar registro"
                else
                    "Salvar alterações"
            )
        }
    }
}