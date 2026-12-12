package com.example.p2.controller

import com.example.p2.model.PaoDeQueijo
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.UUID

class PaoController(
    private val db: FirebaseFirestore
) {

    suspend fun inserirPaoDeQueijo(paoDeQueijo: PaoDeQueijo){
        val id = UUID.randomUUID().toString()

        db.collection("paesDeQueijo")
            .document(id)
            .set(paoDeQueijo.copy(id = id))
            .await()
    }

    suspend fun listarPaesDeQueijoPorFilial(idFilial: String) : List<PaoDeQueijo>{
        return db.collection("paesDeQueijo")
            .whereEqualTo("fk_id_unidade", idFilial)
            .get()
            .await()
            .toObjects(PaoDeQueijo::class.java)
    }
}