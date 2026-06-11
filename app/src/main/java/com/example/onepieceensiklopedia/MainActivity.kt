package com.example.onepieceensiklopedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.onepieceensiklopedia.data.model.Lore
import com.example.onepieceensiklopedia.data.model.OnePiece
import com.example.onepieceensiklopedia.data.model.Organisasi
import com.example.onepieceensiklopedia.ui.OnePieceViewModel
import com.example.onepieceensiklopedia.ui.screen.*
import com.example.onepieceensiklopedia.ui.theme.OnePieceEnsiklopediaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OnePieceEnsiklopediaTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val viewModel: OnePieceViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in listOf("home", "organisasi", "lore")) {
                NavigationBar {
                    val categories = listOf("Beranda", "Karakter", "Organisasi", "Lore")
                    val icons = listOf(Icons.Default.Home, Icons.Default.Person, Icons.Default.Star, Icons.Default.Info)

                    categories.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = currentRoute == (if (label == "Organisasi") "organisasi" else if (label == "Lore") "lore" else "home"),
                            onClick = {
                                viewModel.selectCategory(label)
                                when (label) {
                                    "Organisasi" -> navController.navigate("organisasi") { popUpTo(0); launchSingleTop = true }
                                    "Lore" -> navController.navigate("lore") { popUpTo(0); launchSingleTop = true }
                                    else -> navController.navigate("home") { popUpTo(0); launchSingleTop = true }
                                }
                            },
                            label = { Text(label) },
                            icon = { Icon(icons[index], contentDescription = label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            AppNavigation(navController, viewModel)
        }
    }
}

@Composable
fun AppNavigation(navController: NavHostController, viewModel: OnePieceViewModel) {
    // 1. Tambahkan tipe data eksplisit dan initial value agar aman
    val allData by viewModel.allData.collectAsState(initial = emptyList<OnePiece>())
    val organisasiData by viewModel.listOrganisasi.collectAsState(initial = emptyList<Organisasi>())

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { DaftarOnePieceScreen(navController, viewModel) }
        composable("organisasi") { OrganisasiScreen(viewModel, navController) }
        composable("lore") { LoreScreen(viewModel) }

        composable("detail/{title}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title")
            val item = allData.find { it.title == title }
            if (item != null) {
                DetailOnePieceScreen(item, navController)
            }
        }

        composable("organisasi_detail/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            val item = organisasiData.find { it.name == name }
            if (item != null) {
                DetailOrganisasiScreen(item, navController)
            }
        }
    }
}