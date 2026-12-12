package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import com.example.evolutreino.data.entity.GrupoMuscular

@Composable
fun TelaCadastroExercicio(
    grupo: GrupoMuscular,
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit,
    onSalvar: (String) -> Unit
) {
    var nome by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onVoltar) {
            Text("Voltar")
        }

        Text(
            text = "Cadastrar exercício",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Grupo muscular: ${grupo.nome}")

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome do exercício") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = { onSalvar(nome.trim()) },
            enabled = nome.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar exercício")
        }
    }
}