package com.example.guiabillar.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

@Composable
fun ConsejosScreen() {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color(0xFFF1F1F1)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF356859))
                    .padding(vertical = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Consejos para Mejorar",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaConsejos().forEach { consejo ->
                    var expandido by remember { mutableStateOf(false) }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { expandido = !expandido },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = consejo.titulo,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1F1F1F),
                                    modifier = Modifier.weight(1f),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Icon(
                                    imageVector = if (expandido) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = if (expandido) "Colapsar" else "Expandir",
                                    tint = Color(0xFF356859)
                                )
                            }

                            if (expandido) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = consejo.descripcion,
                                    color = Color(0xFF333333),
                                    fontSize = 16.sp,
                                    lineHeight = 22.sp,
                                    textAlign = TextAlign.Start
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class Consejo(val titulo: String, val descripcion: String)

fun listaConsejos(): List<Consejo> {
    return listOf(
        Consejo(
            "1. Practica la puntería",
            "Alinea tu visión con el taco y la bola. Tómate tu tiempo para ajustar el ángulo antes de disparar. Usa tiros simples para fortalecer tu precisión."
        ),
        Consejo(
            "2. Controla la fuerza",
            "No todos los tiros requieren potencia. Aprende a usar diferentes niveles de fuerza para controlar la posición de la blanca tras el impacto."
        ),
        Consejo(
            "3. Aprende a usar efectos",
            "Conocer cómo aplicar efecto lateral, retroceso o avance te permitirá preparar mejor el siguiente tiro. Es clave para jugadores avanzados."
        ),
        Consejo(
            "4. Analiza la mesa",
            "Antes de tirar, identifica las bolas más accesibles, las posibles combinaciones y cómo afectará tu jugada al rival."
        ),
        Consejo(
            "5. Mantén una postura firme",
            "Una postura sólida te da estabilidad. Asegúrate de tener buena base con los pies separados y el cuerpo relajado."
        ),
        Consejo(
            "6. Sé paciente",
            "El billar no es solo potencia, sino estrategia. No te apresures, evalúa cada jugada como parte de un plan."
        ),
        Consejo(
            "7. Aprende de tus errores",
            "Después de cada partida, reflexiona en qué fallaste. La mejora viene de la autocrítica y la práctica constante."
        )
    )
}
