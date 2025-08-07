package com.example.guiabillar.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.guiabillar.screen.*

@Composable
fun BillarNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "menu",
        modifier = modifier
    ) {
        composable("menu") {
            MenuScreen(navController = navController)
        }
        composable("reglas") {
            ReglasScreen()
        }
        composable("consejos") {
            ConsejosScreen()
        }
        composable("ejercicios_con_mesa") {
            EjerciciosConMesaScreen()
        }
        composable("ejercicios_sin_mesa") {
            EjerciciosSinMesaScreen()
        }
        composable("tipos_tiros") {
            TiposDeTirosScreen()
        }
    }
}
