package com.example.p2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.p2.controller.FilialController
import com.example.p2.controller.PaoController
import com.example.p2.navigation.AppNavigation
import com.example.p2.view.Estatisticas
import com.example.p2.view.TelaInicial
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Firebase.firestore
        val filialController = FilialController(db)
        val paoController = PaoController(db)

        setContent {
            AppNavigation(filialController = filialController, paoController = paoController)
        }
    }
}