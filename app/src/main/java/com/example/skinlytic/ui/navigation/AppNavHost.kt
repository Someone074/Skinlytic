package com.example.skinlytic.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.skinlytic.SkinlyticApplication
import com.example.skinlytic.ui.screens.RoutineCatalogScreen
import com.example.skinlytic.ui.viewmodel.CosmeticViewModel
import com.example.skinlytic.ui.viewmodel.CosmeticViewModelFactory
import com.example.skinlytic.ui.screens.CosmeticEditorScreen
import com.example.skinlytic.ui.screens.HomeScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val app = context.applicationContext as SkinlyticApplication

    val cosmeticViewModel: CosmeticViewModel = viewModel(
        factory = CosmeticViewModelFactory(app.repository)
    )

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppRoute.RoutineCatalog.path,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppRoute.Home.path) {
                HomeScreen(
                    onOpenDayRoutine = {
                        navController.navigate(AppRoute.RoutineCatalog.createRoute(true)) {
                            launchSingleTop = true
                        }
                    },
                    onOpenNightRoutine = {
                        navController.navigate(AppRoute.RoutineCatalog.createRoute(false)) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(
                route = AppRoute.RoutineCatalog.path,
                arguments = listOf(
                    navArgument(AppRoute.RoutineCatalog.ARG_ROUTINE_TYPE) {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val routineArg = backStackEntry.arguments
                    ?.getString(AppRoute.RoutineCatalog.ARG_ROUTINE_TYPE)
                val screenIsDaytime = routineArg != AppRoute.RoutineCatalog.ROUTINE_NIGHT

                RoutineCatalogScreen(
                    viewModel = cosmeticViewModel,
                    isDaytime = screenIsDaytime,
                    onSwitchRoutine = {
                        val nextIsDaytime = !screenIsDaytime
                        navController.navigate(AppRoute.RoutineCatalog.createRoute(nextIsDaytime))
                    },
                    onGoHome = {
                        navController.navigate(AppRoute.Home.path)
                    },
                    onAddCosmetic = {
                        navController.navigate(
                            AppRoute.CosmeticEditor.createRoute(
                                isDaytime = screenIsDaytime,
                                cosmeticId = AppRoute.CosmeticEditor.NEW_COSMETIC_ID
                            )
                        )
                    },
                    onCosmeticClick = { cosmeticId ->
                        navController.navigate(
                            AppRoute.CosmeticEditor.createRoute(
                                isDaytime = screenIsDaytime,
                                cosmeticId = cosmeticId
                            )
                        )
                    }
                )
            }

            composable(
                route = AppRoute.CosmeticEditor.path,
                arguments = listOf(
                    navArgument(AppRoute.CosmeticEditor.ARG_ROUTINE_TYPE) {
                        type = NavType.StringType
                    },
                    navArgument(AppRoute.CosmeticEditor.ARG_COSMETIC_ID) {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->
                val routineArg = backStackEntry.arguments
                    ?.getString(AppRoute.CosmeticEditor.ARG_ROUTINE_TYPE)
                val editorIsDaytime = routineArg != AppRoute.CosmeticEditor.NEW_COSMETIC_ID.toString() &&
                        routineArg != AppRoute.RoutineCatalog.ROUTINE_NIGHT
                val id = backStackEntry.arguments
                    ?.getInt(AppRoute.CosmeticEditor.ARG_COSMETIC_ID)
                    ?: AppRoute.CosmeticEditor.NEW_COSMETIC_ID

                CosmeticEditorScreen(
                    cosmeticId = id,
                    isDaytime = editorIsDaytime,
                    viewModel = cosmeticViewModel,
                    onComeback = { navController.popBackStack() },
                    onSavedCosmetic = { finalIsDaytime -> // Lleva a la rutina final
                        val targetRoute = AppRoute.RoutineCatalog.createRoute(isDaytime = finalIsDaytime)
                        navController.navigate(targetRoute) {
                            popUpTo(AppRoute.CosmeticEditor.path) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }
    }
}