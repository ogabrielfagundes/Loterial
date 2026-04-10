package com.example.loterial.controller

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.loterial.view.detail.BetListDetailScreen
import com.example.loterial.view.home.HomeScreen
import com.example.loterial.view.lotofacil.LotoFacilScreen
import com.example.loterial.view.megasena.MegaScreen
import com.example.loterial.view.quina.QuinaScreen
import com.example.loterial.view.timemania.TimeManiaScreen

@Composable
fun LoteriaApp() {
    val navController = rememberNavController()
    LoteriaAppNavHost(navController = navController)
}

enum class AppRouter(val route: String) {
    HOME("home"),
    MEGA_SENA("megasena"),
    QUINA("quina"),
    LOTOFACIL("lotofacil"),
    TIMEMANIA("timemania"),
    BET_LIST_DETAIL("betListDetail")
}

@Composable
fun LoteriaAppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppRouter.HOME.route
    ) {
        composable(AppRouter.HOME.route) {
            HomeScreen {item ->
                val router = when(item.id) {
                    1 -> AppRouter.MEGA_SENA
                    2 -> AppRouter.QUINA
                    3 -> AppRouter.LOTOFACIL
                    4 -> AppRouter.TIMEMANIA
                    else -> AppRouter.HOME
                }
                navController.navigate(router.route)
            }
        }

        composable(AppRouter.MEGA_SENA.route) {
            MegaScreen(
                onBackClick = {
                    navController.navigateUp()
                },

                onMenuClick = {
                    navController.navigate(AppRouter.BET_LIST_DETAIL.route + "/$it")
                }
            )
        }

        composable(AppRouter.QUINA.route) {
            QuinaScreen (
                onBackClick = {
                    navController.navigateUp()
                },

                onMenuClick = {
                    navController.navigate(AppRouter.BET_LIST_DETAIL.route + "/$it")
                }
            )
        }
        composable(AppRouter.LOTOFACIL.route) {
            LotoFacilScreen(
                onBackClick = {
                    navController.navigateUp()
                },

                onMenuClick = {
                    navController.navigate(AppRouter.BET_LIST_DETAIL.route + "/$it")
                }
            )
        }
        composable(AppRouter.TIMEMANIA.route) {
            TimeManiaScreen(
                onBackClick = {
                    navController.navigateUp()
                },

                onMenuClick = {
                    navController.navigate(AppRouter.BET_LIST_DETAIL.route + "/$it")
                }
            )
        }
        composable(
            route = AppRouter.BET_LIST_DETAIL.route + "/{type}",
            arguments = listOf(
                navArgument("type") {
                    type = NavType.StringType
                }
            )
        ) {
            BetListDetailScreen()
        }
    }
}