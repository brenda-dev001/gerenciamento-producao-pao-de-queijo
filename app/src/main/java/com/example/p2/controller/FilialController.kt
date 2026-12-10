package com.example.p2.controller

import com.example.p2.model.Filial
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FilialController(
    private val db: FirebaseFirestore
) {
    suspend fun inserirFilial(filial: Filial){
        db.collection("filial")
            .document(filial.id)
            .set(filial)
            .await()
    }
}