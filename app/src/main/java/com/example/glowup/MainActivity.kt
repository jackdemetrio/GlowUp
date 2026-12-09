package com.example.glowup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.glowup.screens.ProductListScreen
import com.example.glowup.screens.ProductDetailScreen
import com.example.glowup.viewmodel.ProductViewModel
import com.example.glowup.ui.theme.GlowUpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GlowUpTheme {
                GlowUpApp()
            }
        }
    }
}

@Composable
fun GlowUpApp() {

    val navController = rememberNavController()
    val productViewModel: ProductViewModel = viewModel()
    val state by productViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {
            ProductListScreen(
                viewModel = productViewModel,
                onProductClick = { product ->
                    navController.navigate("detail/${product.id}")
                }
            )
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id")

            val product = state.products.find {
                it.id == id
            }

            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            } else {
                Text("Produto não encontrado.")
            }
        }
    }
}