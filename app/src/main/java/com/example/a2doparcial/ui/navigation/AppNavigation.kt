package com.example.a2doparcial.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a2doparcial.ui.detalle.ProductoDetailScreen
import com.example.a2doparcial.ui.favoritos.FavoritosScreen
import com.example.a2doparcial.ui.mercado.ProductoListScreen
import com.example.a2doparcial.ui.resenas.ProductoResenaScreen

private const val RUTA_LISTA = "lista"
private const val RUTA_DETALLE = "detalle"
private const val RUTA_RESENAS = "resenas"
private const val RUTA_FAVORITOS = "favoritos"

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RUTA_LISTA) {
        composable(RUTA_LISTA) {
            ProductoListScreen(
                onProductoClick = { id -> navController.navigate("$RUTA_DETALLE/$id") },
                onVerFavoritos = { navController.navigate(RUTA_FAVORITOS) }
            )
        }

        composable(
            route = "$RUTA_DETALLE/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) {
            ProductoDetailScreen(
                onVolver = { navController.popBackStack() },
                onVerResenas = { id -> navController.navigate("$RUTA_RESENAS/$id") }
            )
        }

        composable(
            route = "$RUTA_RESENAS/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.IntType })
        ) {
            ProductoResenaScreen(
                onVolver = { navController.popBackStack() }
            )
        }

        composable(RUTA_FAVORITOS) {
            FavoritosScreen(
                onVolver = { navController.popBackStack() },
                onProductoClick = { id -> navController.navigate("$RUTA_DETALLE/$id") }
            )
        }
    }
}
