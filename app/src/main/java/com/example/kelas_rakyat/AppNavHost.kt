package com.example.kelas_rakyat

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.kelas_rakyat.ui_pelajar.*
import com.example.kelas_rakyat.ui_user.LoginScreen
import com.example.kelas_rakyat.ui_user.RegisterScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // AUTH
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }

        // MAIN NAVIGATION (bottom bar)
        composable("main") { MainScreen(navController) }

        // HALAMAN LAIN
        composable("homePengajar") { HomePengajarScreen(navController) }
        composable("courses") { CoursesScreen(navController) }
        composable("kelasSaya") { KelasSayaScreen(navController) }
        composable("editProfile") { EditProfileScreen(navController) }


        composable(
            route = "detailKelas/{kelasId}",
            arguments = listOf(navArgument("kelasId") { type = NavType.IntType })
        ) { backStackEntry ->
            val kelasId = backStackEntry.arguments?.getInt("kelasId") ?: 0
            DetailKelasScreen(navController, kelasId)
        }

        composable(
            route = "formDaftarKelas/{kelasId}",
            arguments = listOf(navArgument("kelasId") { type = NavType.IntType })
        ) { backStackEntry ->
            val kelasId = backStackEntry.arguments?.getInt("kelasId") ?: 0
            DaftarKelasFormScreen(navController, kelasId)
        }
        composable("tambahkelas") {
            TambahKelasScreen(navController)
        }

        composable(
            route = "materi/{kelasId}",
            arguments = listOf(navArgument("kelasId") { type = NavType.IntType })
        ) { backStackEntry ->
            val kelasId = backStackEntry.arguments?.getInt("kelasId") ?: 0
            MateriScreen(navController, kelasId)
        }

        composable("daftarPelajar") { DaftarPelajar(navController) }
    }
}
