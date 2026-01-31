package com.example.remedialucp2.view.route.uicontroller

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.remedialucp2.view.DetailBukuScreen
import com.example.remedialucp2.view.EditBukuScreen
import com.example.remedialucp2.view.EntryBukuScreen
import com.example.remedialucp2.view.HomeScreen
import com.example.remedialucp2.view.route.DestinasiDetail
import com.example.remedialucp2.view.route.DestinasiEdit
import com.example.remedialucp2.view.route.DestinasiEntry
import com.example.remedialucp2.view.route.DestinasiHome

@Composable
fun BukuApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                onDetailClick = { id ->
                    navController.navigate("${DestinasiDetail.route}/$id")
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntryBukuScreen(
                navigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.bukuIdArg) {
                type = NavType.StringType
            })
        ) {
            DetailBukuScreen(
                navigateBack = { navController.popBackStack() },
                navigateToEditItem = { id ->
                    navController.navigate("${DestinasiEdit.route}/$id")
                }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.bukuIdArg) {
                type = NavType.StringType
            })
        ) {
            EditBukuScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}