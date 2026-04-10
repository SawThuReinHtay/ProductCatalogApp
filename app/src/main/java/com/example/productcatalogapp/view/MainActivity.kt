package com.example.productcatalogapp.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.productcatalogapp.R
import com.example.productcatalogapp.data.ProductRepository
import com.example.productcatalogapp.data.local.AppDatabase
import com.example.productcatalogapp.ui.theme.ProductCatalogAppTheme
import com.example.productcatalogapp.viewmodel.ProductDetailViewModel
import com.example.productcatalogapp.viewmodel.ProductDetailViewModelFactory
import com.example.productcatalogapp.viewmodel.ProductViewModel
import com.example.productcatalogapp.viewmodel.ProductViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductCatalogAppTheme {
                ProductCatalogAppApp()
            }
        }
    }
}

@Composable
fun ProductCatalogAppApp() {
    val navController = rememberNavController()
    val currentRoute = currentRoute(navController)

    Scaffold(
        bottomBar = {
            if (currentRoute != "login") {
                BottomNavigationBar(navController)
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "login"

        ) {
            composable("login") {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }

            composable(AppDestinations.HOME.route) {
                val context = LocalContext.current
                val db = AppDatabase.getDatabase(context)
                val dao = db.favoriteDao()

                val repository = ProductRepository(dao)

                val viewModel: ProductViewModel = viewModel(
                    factory = ProductViewModelFactory(repository)
                )

                ProductScreen(
                    innerPadding = innerPadding,
                    navController = navController,
                    viewModel = viewModel
                )
            }

            composable(AppDestinations.FAVORITES.route) {
                FavoritesScreen(
                    innerPadding = innerPadding,
                    navController = navController
                )
            }

            composable(AppDestinations.PROFILE.route) {
                ProfileScreen(navController)
            }

            composable("productDetail/{id}") { backStackEntry ->

                val idString = backStackEntry.arguments?.getString("id")
                val productId = idString?.toIntOrNull()
                val context = LocalContext.current
                val db = AppDatabase.getDatabase(context)
                val dao = db.favoriteDao()

                val repository = ProductRepository(dao) // or inject it properly

                val viewModel: ProductDetailViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                    factory = ProductDetailViewModelFactory(repository)
                )

                if (productId != null) {
                    ProductDetailScreen(
                        viewModel = viewModel,
                        productId = productId
                    )
                } else {
                    Text("Invalid Product ID")
                }
            }


        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {

    val items = listOf(
        AppDestinations.HOME,
        AppDestinations.FAVORITES,
        AppDestinations.PROFILE
    )

    NavigationBar {

        val currentRoute = currentRoute(navController)

        items.forEach { destination ->

            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(destination.icon),
                        contentDescription = destination.label,
                        modifier = Modifier.size(30.dp),
                        tint = if (currentRoute == destination.route)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                label = { Text(destination.label) },
                selected = currentRoute == destination.route,
                onClick = {
                    navController.navigate(destination.route) {
                        popUpTo(AppDestinations.HOME.route)
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

@Composable
fun currentRoute(navController: NavHostController): String? {
    val backStackEntry = navController.currentBackStackEntryAsState()
    return backStackEntry.value?.destination?.route
}

enum class AppDestinations(
    val route: String,
    val label: String,
    val icon: Int,
) {
    HOME("home", "Home", R.drawable.ic_home),
    FAVORITES("favorites", "Favorites", R.drawable.ic_favorite),
    PROFILE("profile", "Profile", R.drawable.ic_account_box)
}

