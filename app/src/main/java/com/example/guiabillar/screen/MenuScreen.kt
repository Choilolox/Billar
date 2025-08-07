package com.example.guiabillar.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.guiabillar.components.Header

@Composable
fun MenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Header(title = "Guía Billar")

        Spacer(modifier = Modifier.height(24.dp))

        MenuButton("Modos de Juego") {
            navController.navigate("reglas")
        }

        Spacer(modifier = Modifier.height(12.dp))

        MenuButton("Consejos para Mejorar") {
            navController.navigate("consejos")
        }

        Spacer(modifier = Modifier.height(12.dp))

        MenuButton("Ejercicios con Mesa") {
            navController.navigate("ejercicios_con_mesa")
        }

        Spacer(modifier = Modifier.height(12.dp))

        MenuButton("Ejercicios sin Mesa") {
            navController.navigate("ejercicios_sin_mesa")
        }

        Spacer(modifier = Modifier.height(12.dp))

        MenuButton("Tipos de Tiros") {
            navController.navigate("tipos_tiros")
        }
    }
}

@Composable
fun MenuButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
