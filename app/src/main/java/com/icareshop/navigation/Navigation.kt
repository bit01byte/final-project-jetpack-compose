package com.icareshop.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.icareshop.ui.screens.*
import com.icareshop.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Home : Screen("home")
    data object Categories : Screen("categories")
    data object Cart : Screen("cart")
    data object Favorites : Screen("favorites")
    data object Account : Screen("account")
    data object AccountEdit : Screen("account_edit")
    data object ProductDetails : Screen("product_details/{productId}") {
        fun createRoute(productId: Int) = "product_details/$productId"
    }
}

sealed class BottomNavItem(val route: String, val title: String, val icon: String) {
    data object Home : BottomNavItem("home", "Home", "home")
    data object Categories : BottomNavItem("categories", "Categories", "grid")
    data object Cart : BottomNavItem("cart", "Cart", "cart")
    data object Favorites : BottomNavItem("favorites", "Favorite", "heart")
    data object Account : BottomNavItem("account", "Account", "person")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                onLoginClick = {
                    viewModel.login()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetails.createRoute(productId))
                },
                onSearchClick = { /* Handle search */ },
                onNotificationClick = { /* Handle notification */ },
                onCategoriesClick = {
                    navController.navigate(Screen.Categories.route)
                }
            )
        }

        composable(Screen.Categories.route) {
            CategoriesScreen(
                viewModel = viewModel,
                onCategoryClick = { categoryId ->
                    // Navigate to category products
                }
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                viewModel = viewModel,
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetails.createRoute(productId))
                },
                onCheckoutClick = { /* Handle checkout */ },
                onHomeClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(
                viewModel = viewModel,
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetails.createRoute(productId))
                },
                onHomeClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Account.route) {
            AccountScreen(
                viewModel = viewModel,
                onEditProfileClick = {
                    navController.navigate(Screen.AccountEdit.route)
                },
                onLogoutClick = {
                    viewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onMenuItemClick = { menuItem ->
                    // Handle menu item clicks
                }
            )
        }

        composable(Screen.AccountEdit.route) {
            AccountEditScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaveClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.ProductDetails.route,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailsScreen(
                productId = productId,
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onCartClick = {
                    navController.navigate(Screen.Cart.route)
                }
            )
        }
    }
}
