package com.example.guiabillar.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        val botones = listOf(
            "Modos de Juego" to "reglas",
            "Consejos para Mejorar" to "consejos",
            "Ejercicios en Mesa" to "ejercicios_con_mesa",
            "Ejercicios sin Mesa" to "ejercicios_sin_mesa",
            "Tipos de Tiros" to "tipos_de_tiros",
            "Mis Apuntes" to "notas" // NUEVO BOTÓN
        )

        botones.forEach { (texto, ruta) ->
            Button(
                onClick = { navController.navigate(ruta) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(texto)
            }
        }
    }
}
