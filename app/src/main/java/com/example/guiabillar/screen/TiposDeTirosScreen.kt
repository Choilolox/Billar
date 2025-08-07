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
fun TiposDeTirosScreen() {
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
                    text = "Tipos de Tiros",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                listaTiposDeTiro().forEach { tiro ->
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
                                    text = tiro.nombre,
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
                                    text = tiro.descripcion,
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

data class TipoDeTiro(val nombre: String, val descripcion: String)

fun listaTiposDeTiro(): List<TipoDeTiro> {
    return listOf(
        TipoDeTiro(
            "Tiro recto",
            "El tiro más básico del billar. La bola blanca impacta directamente al centro de la bola objetivo. Ideal para aprender precisión y alineación."
        ),
        TipoDeTiro(
            "Tiro con retroceso (Draw Shot)",
            "Se aplica cuando se golpea la bola blanca por debajo de su centro. Esto provoca que, tras el impacto, retroceda hacia atrás. Muy útil para reposicionamiento."
        ),
        TipoDeTiro(
            "Tiro con avance (Follow Shot)",
            "Se ejecuta golpeando la bola blanca por encima del centro. Luego de impactar la bola objetivo, la blanca continúa avanzando en la misma dirección."
        ),
        TipoDeTiro(
            "Tiro con efecto lateral (Side Spin)",
            "Aplicando el taco a la izquierda o derecha del centro de la bola blanca, se genera efecto que modifica el ángulo tras tocar bandas o la bola objetivo."
        ),
        TipoDeTiro(
            "Tiro de banda",
            "Implica que la bola blanca o la bola objetivo toquen una o más bandas antes o después del impacto. Esencial para escapes o posicionamientos."
        ),
        TipoDeTiro(
            "Tiro de combinación",
            "Se utiliza para embocar una bola indirectamente mediante otra bola. Requiere cálculo de ángulos y suele usarse cuando no hay línea directa al objetivo."
        ),
        TipoDeTiro(
            "Tiro de salto (Jump Shot)",
            "Consiste en hacer que la bola blanca salte sobre otra bola para alcanzar su objetivo. Se logra con un golpe hacia abajo y controlado. No se permite en todas las reglas."
        ),
        TipoDeTiro(
            "Tiro masse (efecto curvo)",
            "Es un tiro avanzado donde se aplica un fuerte efecto lateral que curva la trayectoria de la bola blanca. Se utiliza para evitar obstáculos o lograr trayectorias creativas."
        )
    )
}
