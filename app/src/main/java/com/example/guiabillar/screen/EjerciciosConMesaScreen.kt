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
fun EjerciciosConMesaScreen() {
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
                    text = "Ejercicios con Mesa",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaEjerciciosConMesa().forEach { ejercicio ->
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

data class EjercicioConMesa(val titulo: String, val descripcion: String)

fun listaEjerciciosConMesa(): List<EjercicioConMesa> {
    return listOf(
        EjercicioConMesa(
            "1. Tiro recto repetido",
            "Coloca una bola a una distancia recta de la tronera y practica embocarla sin modificar el ángulo. Mejora tu puntería y control de fuerza."
        ),
        EjercicioConMesa(
            "2. Control de la blanca",
            "Emboca una bola y observa cómo se comporta la blanca. Intenta detenerla, retrocederla o moverla hacia adelante para entender el efecto."
        ),
        EjercicioConMesa(
            "3. Efectos laterales",
            "Practica golpear la blanca con efecto izquierdo o derecho y ve cómo cambia el ángulo después del rebote en la banda."
        ),
        EjercicioConMesa(
            "4. Posicionamiento para el siguiente tiro",
            "Emboca una bola y planea dónde debe quedar la blanca para tu próximo tiro. Esto entrena tu visión estratégica."
        ),
        EjercicioConMesa(
            "5. Serie de embocadas seguidas",
            "Coloca varias bolas alineadas y embócalas una tras otra sin fallar. Aumenta la dificultad agregando efectos o control de posición."
        ),
        EjercicioConMesa(
            "6. Rompimiento controlado",
            "Coloca las bolas en triángulo y practica el tiro de rompimiento enfocándote en control y dispersión efectiva."
        )
    )
}
