package com.example.spacesreservation.ui.navigation

sealed class Routes (val route: String){
    object SpaceDetailRoute : Routes(route = "space_datail")
    object SpaceListRoute : Routes(route = "space_list")
}