package com.example.p2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.p2.controller.FilialController
import com.example.p2.view.FilialTela
import com.example.p2.view.InserirFilialTela

@Composable
fun AppNavigation(
    filialController: FilialController,
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "filiais"
    ){
        composable("filiais"){
            FilialTela(
                filialController,
                onVoltarClick = {
                    navController.popBackStack()
                },
                onInserirClick = {
                    navController.navigate("inserirFilial")
                }
            )
        }

        composable("inserirFilial"){
            InserirFilialTela(
                filialController,
                onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}