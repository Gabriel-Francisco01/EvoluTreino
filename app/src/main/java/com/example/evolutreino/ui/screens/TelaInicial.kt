package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.evolutreino.data.entity.GrupoMuscular

@Composable
fun TelaInicial(modifier: Modifier = Modifier, onGrupoSelecionado: (GrupoMuscular) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "EvoluTreino",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(text = "Selecione um grupo muscular")

        GrupoMuscular.entries.chunked(2).forEach { grupos ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                grupos.forEach { grupo ->
                    Button(
                        onClick = { onGrupoSelecionado(grupo) },
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                    ) {
                        Text(text = grupo.nome)
                    }
                }
            }
        }
    }
}