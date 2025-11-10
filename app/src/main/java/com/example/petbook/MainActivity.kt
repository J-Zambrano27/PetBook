package com.example.petbook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.petbook.data.PetRepository
import com.example.petbook.ui.add.AddPetScreen
import com.example.petbook.ui.add.AddPetViewModelFactory
import com.example.petbook.ui.detail.PetDetailScreen
import com.example.petbook.ui.detail.PetDetailViewModelFactory
import com.example.petbook.ui.list.PetListScreen
import com.example.petbook.ui.list.PetListViewModelFactory
import com.example.petbook.ui.theme.PetBookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()

        val petRepository = PetRepository(applicationContext)

        setContent {
            PetBookTheme {
                PetBookApp(petRepository)
            }
        }
    }
}

@Composable
fun PetBookApp(petRepository: PetRepository) {
    val navController = rememberNavController()

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate("add_pet") },
                icon = { Icon(Icons.Default.Add, contentDescription = "Nueva mascota") },
                text = { Text("Nueva mascota") }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "pet_list",
            modifier = Modifier.padding(padding)
        ) {
            composable("pet_list") {
                val viewModel: com.example.petbook.ui.list.PetListViewModel = viewModel(
                    factory = PetListViewModelFactory(petRepository)
                )
                PetListScreen(viewModel = viewModel) {
                    navController.navigate("pet_detail/${it}")
                }
            }
            composable(
                "pet_detail/{petId}",
                arguments = listOf(navArgument("petId") { type = NavType.IntType })
            ) { backStackEntry ->
                val petId = backStackEntry.arguments?.getInt("petId") ?: 0
                val viewModel: com.example.petbook.ui.detail.PetDetailViewModel = viewModel(
                    factory = PetDetailViewModelFactory(petRepository)
                )
                PetDetailScreen(
                    viewModel = viewModel,
                    petId = petId,
                    onBackClick = { navController.popBackStack() }
                )
            }
            composable("add_pet") {
                val viewModel: com.example.petbook.ui.add.AddPetViewModel = viewModel(
                    factory = AddPetViewModelFactory(petRepository)
                )
                AddPetScreen(viewModel = viewModel) {
                    navController.popBackStack()
                }
            }
        }
    }
}
