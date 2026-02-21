package org.delcom.pam_2026_p3_ifs23055_dongenganak.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_2026_p3_ifs23055_dongenganak.helper.ConstHelper
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.screens.DongengDetailScreen
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.screens.DongengScreen
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.screens.HomeScreen
import org.delcom.pam_2026_p3_ifs23055_dongenganak.ui.screens.ProfileScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold { _ ->
        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFAF5FF))
        ) {
            // Home
            composable(
                route = ConstHelper.RouteNames.Home.path,
            ) { _ ->
                HomeScreen(navController = navController)
            }

            // Profile
            composable(
                route = ConstHelper.RouteNames.Profile.path,
            ) { _ ->
                ProfileScreen(navController = navController)
            }

            // Dongeng List
            composable(
                route = ConstHelper.RouteNames.Dongeng.path,
            ) { _ ->
                DongengScreen(navController = navController)
            }

            // Dongeng Detail
            composable(
                route = ConstHelper.RouteNames.DongengDetail.path,
                arguments = listOf(
                    navArgument("judul") { type = NavType.StringType },
                )
            ) { backStackEntry ->
                val judulDongeng = backStackEntry.arguments?.getString("judul") ?: ""
                DongengDetailScreen(
                    navController = navController,
                    judulDongeng = judulDongeng
                )
            }
        }
    }
}
