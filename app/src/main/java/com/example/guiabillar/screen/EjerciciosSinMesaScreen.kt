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
fun EjerciciosSinMesaScreen() {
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
                    text = "Ejercicios sin Mesa",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaEjerciciosSinMesa().forEach { ejercicio ->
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
                                    text = ejercicio.titulo,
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
                                    text = ejercicio.descripcion,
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

data class EjercicioSinMesa(val titulo: String, val descripcion: String)

fun listaEjerciciosSinMesa(): List<EjercicioSinMesa> {
    return listOf(
        EjercicioSinMesa(
            "1. Visualización mental",
            "Imagina una partida en tu mente. Visualiza cómo harías cada tiro y cómo se moverían las bolas. Esto mejora tu capacidad táctica sin estar frente a una mesa."
        ),
        EjercicioSinMesa(
            "2. Postura frente al espejo",
            "Practica tu postura frente a un espejo con un taco o palo simulado. Ajusta tu alineación, agarre y altura. Te ayudará a fijar hábitos posturales correctos."
        ),
        EjercicioSinMesa(
            "3. Entrenamiento ocular",
            "Ejercita tu enfoque alternando la vista entre un objeto cercano y otro lejano. Mejora tu precisión visual y enfoque entre bola blanca y objetivo."
        ),
        EjercicioSinMesa(
            "4. Agarre del taco",
            "Sin necesidad de mesa, practica cómo sujetar el taco con firmeza pero sin tensión. Aprende a moverlo recto y controlado desde tu hombro."
        ),
        EjercicioSinMesa(
            "5. Meditación y respiración",
            "Respira profundo antes de cada visualización. El control mental reduce la presión y mejora tu enfoque durante las partidas reales."
        ),
        EjercicioSinMesa(
            "6. Revisión de partidas grabadas",
            "Analiza videos de tus partidas o de profesionales. Aprende de sus decisiones, errores y posiciones para aplicar en tu propio juego."
        )
    )
}
