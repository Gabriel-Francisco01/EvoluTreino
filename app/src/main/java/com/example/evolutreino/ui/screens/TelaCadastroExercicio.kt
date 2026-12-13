package com.example.evolutreino.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.evolutreino.R
import com.example.evolutreino.data.entity.Exercicio
import com.example.evolutreino.data.entity.GrupoMuscular

@Composable
fun TelaCadastroExercicio(
    grupo: GrupoMuscular,
    modifier: Modifier = Modifier,
    exercicio: Exercicio? = null,
    onVoltar: () -> Unit,
    onSalvar: (String) -> Unit
) {
    var nome by rememberSaveable(exercicio?.id) {
        mutableStateOf(exercicio?.nome ?: "")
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

        Icon(
            painter = painterResource(R.drawable.ic_treino),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )

        Text(
            text = if (exercicio == null)
                "Cadastrar exercício"
            else
                "Editar exercício",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = if (exercicio == null)
                "Adicione um exercício à sua rotina."
            else
                "Atualize os dados do exercício.",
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
                    text = "Grupo muscular",
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = grupo.nome,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "Dados do exercício",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome do exercício") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Button(
            onClick = {
                onSalvar(nome.trim())
            },
            enabled = nome.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                if (exercicio == null)
                    "Salvar exercício"
                else
                    "Salvar alterações"
            )
        }
    }
}