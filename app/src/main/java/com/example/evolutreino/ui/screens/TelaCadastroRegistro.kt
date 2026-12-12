package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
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
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onVoltar) {
            Text("Voltar")
        }

        Text(
            text = if (registro == null)
                "Registrar treino"
            else
                "Editar registro",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Exercício: $nomeExercicio")

        OutlinedTextField(
            value = carga,
            onValueChange = { carga = it },
            label = { Text("Carga (kg)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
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
            singleLine = true
        )

        Button(
            onClick = {
                if (dadosValidos && cargaValor != null &&
                    seriesValor != null && repeticoesValor != null
                ) {
                    onSalvar(
                        cargaValor,
                        seriesValor,
                        repeticoesValor
                    )
                }
            },
            enabled = dadosValidos,
            modifier = Modifier.fillMaxWidth()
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