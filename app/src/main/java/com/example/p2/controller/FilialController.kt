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

    suspend fun buscarFilialId(id: String): Filial?{
        return db.collection("filial")
            .document(id)
            .get()
            .await()
            .toObject(Filial::class.java)
    }

    suspend fun atualizarFilial(filial: Filial){
        db.collection("filial")
            .document(filial.id)
            .update(
                mapOf(
                    "cidade" to filial.cidade,
                    "quantFuncionarios" to filial.quantFuncionarios,
                    "prodDiaria" to filial.prodDiaria
                )
            )
            .await()
    }

    suspend fun deletarFilial(idFilial: String){
        val paes = db.collection("paesDeQueijo")
            .whereEqualTo("fk_id_unidade", idFilial)
            .limit(1)
            .get()
            .await()

        if(!paes.isEmpty){
            throw IllegalArgumentException("Não é possivel excluir uma filial que possui pães de queijo!")
        }
        db.document("filial/${idFilial}")
            .delete()
            .await()
    }

    suspend fun totalFiliais(): Int{
        return db.collection("filial")
            .get()
            .await()
            .size()
    }
}