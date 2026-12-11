package com.example.p2.controller

import com.example.p2.model.Filial
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.UUID

class FilialController(
    private val db: FirebaseFirestore
) {
    suspend fun inserirFilial(filial: Filial){
        val id = UUID.randomUUID().toString()

        db.collection("filial")
            .document(id)
            .set(filial.copy(id = id))
            .await()
    }

    suspend fun listarFiliais() : List<Filial>{
        return db.collection("filial")
            .get()
            .await()
            .toObjects(Filial::class.java)
    }
}