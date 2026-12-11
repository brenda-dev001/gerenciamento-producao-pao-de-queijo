package com.example.p2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.p2.controller.FilialController
import com.example.p2.view.FilialTela

@Composable
fun AppNavigation(
    filialController: FilialController,
    controller: FilialController
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "filiais"
    ){
        composable("filiais"){
            FilialTela(
                controller
            )
        }
    }
}