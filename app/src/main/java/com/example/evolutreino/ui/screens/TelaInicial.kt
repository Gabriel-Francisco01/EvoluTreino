package com.example.evolutreino.ui.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.evolutreino.R
import com.example.evolutreino.data.entity.GrupoMuscular
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.luminance
import androidx.compose.runtime.remember

@Composable
fun TelaInicial(
    modifier: Modifier = Modifier,
    onGrupoSelecionado: (GrupoMuscular) -> Unit
) {
    val cores = MaterialTheme.colorScheme
    val baseIcone = if (cores.surfaceVariant.luminance() < 0.5f) {
        cores.onSurfaceVariant
    } else {
        cores.onSurface
    }
    val filtroIcones = remember(baseIcone, cores.primary) {
        filtroGruposMusculares(baseIcone, cores.primary)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_treino),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )

            Text(
                text = "EvoluTreino",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Supere seus limites.",
            color = MaterialTheme.colorScheme.primary
        )

        HorizontalDivider()

        Text(
            text = "Grupos musculares",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Selecione o grupo que deseja treinar.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        GrupoMuscular.entries.chunked(2).forEach { grupos ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                grupos.forEach { grupo ->

                    Card(
                        onClick = { onGrupoSelecionado(grupo) },
                        modifier = Modifier
                            .weight(1f)
                            .height(105.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor =
                                MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Image(
                                painter = painterResource(
                                    when (grupo) {
                                        GrupoMuscular.OMBRO -> R.drawable.ic_ombro
                                        GrupoMuscular.BICEPS -> R.drawable.ic_biceps
                                        GrupoMuscular.TRICEPS -> R.drawable.ic_triceps
                                        GrupoMuscular.PEITO -> R.drawable.ic_peito
                                        GrupoMuscular.COSTAS -> R.drawable.ic_costas
                                        GrupoMuscular.PERNAS -> R.drawable.ic_pernas
                                        GrupoMuscular.GLUTEOS -> R.drawable.ic_gluteos
                                        GrupoMuscular.DIVERSOS -> R.drawable.ic_treino
                                    }
                                ),
                                contentDescription = null,
                                colorFilter = if (grupo == GrupoMuscular.DIVERSOS) {
                                    ColorFilter.tint(cores.primary)
                                } else {
                                    filtroIcones
                                },
                                modifier = Modifier.size(32.dp)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = grupo.nome,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun filtroGruposMusculares(base: Color, destaque: Color): ColorFilter {
    val matriz = ColorMatrix()

    fun ajustarCanal(canal: Int, tomBase: Float, tomDestaque: Float) {
        val escala = (tomDestaque - tomBase) * 255f / 95f
        matriz[canal, 0] = -escala
        matriz[canal, 1] = 0f
        matriz[canal, 2] = escala
        matriz[canal, 4] = tomBase * 255f + 43f * escala
    }

    ajustarCanal(0, base.red, destaque.red)
    ajustarCanal(1, base.green, destaque.green)
    ajustarCanal(2, base.blue, destaque.blue)

    return ColorFilter.colorMatrix(matriz)
}
