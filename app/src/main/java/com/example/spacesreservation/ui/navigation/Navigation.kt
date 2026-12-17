package com.example.spacesreservation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spacesreservation.ui.screen.space.SpaceListScreen
import com.example.spacesreservation.ui.viewmodel.SpacesViewModel

@Composable
fun Navigator(){
    val navController = rememberNavController()
    val spacesViewModel: SpacesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.SpaceDetailRoute.route){
        composable(Routes.SpaceDetailRoute.route){
       //     SpaceListScreen(spacesViewModel, navigate = {navController.navigate(Routes.)})
        }
    }
}