package com.example.p2.controller

import android.util.Log
import com.example.p2.model.Filial
import com.example.p2.model.PaoDeQueijo
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObjects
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

    suspend fun buscarPaoDeQueijoPorId(id: String): PaoDeQueijo?{
        return db.collection("paesDeQueijo")
            .document(id)
            .get()
            .await()
            .toObject(PaoDeQueijo::class.java)
    }

    suspend fun atualizarPaoDeQueijo(paoDeQueijo: PaoDeQueijo){
        db.collection("paesDeQueijo")
            .document(paoDeQueijo.id)
            .update(
                mapOf(
                    "nome" to paoDeQueijo.nome,
                    "tipo" to paoDeQueijo.tipo,
                    "aroma" to paoDeQueijo.aroma,
                    "aparencia" to paoDeQueijo.aparencia,
                    "formato" to paoDeQueijo.formato,
                    "sabor" to paoDeQueijo.sabor,
                    "preco" to paoDeQueijo.preco
                )
            )
            .await()
    }

    suspend fun deletarPaoDeQueijo(paoDeQueijo: PaoDeQueijo){
        db.document("paesDeQueijo/${paoDeQueijo.id}")
            .delete()
            .await()
    }

    suspend fun totalDePaes(): Int{
        return listarPaoDeQueijos().size
    }

    suspend fun listarPaoDeQueijos(): List<PaoDeQueijo>{
        return db.collection("paesDeQueijo")
            .get()
            .await()
            .toObjects(PaoDeQueijo::class.java)
    }

    suspend fun paoDeQueijoMaisCaro(): List<PaoDeQueijo>{
        val lista = listarPaoDeQueijos()
        val maiorValor = lista.maxOfOrNull { it.preco } ?: return emptyList()

        return lista.filter { it.preco == maiorValor }
    }

    suspend fun ordenarPaoMaisGostoso(): List<PaoDeQueijo>{
        val lista = listarPaoDeQueijos()
        return lista.sortedByDescending { it.sabor }
    }

    suspend fun paoMaiorAroma(): List<PaoDeQueijo>{
        val lista = listarPaoDeQueijos()
        val maiorAroma = lista.maxOfOrNull { it.aroma } ?: return emptyList()
        return lista.filter { it.aroma == maiorAroma }
    }

    suspend fun paesComPiorAparencia(): List<String>{
        val lista = listarPaoDeQueijos()
        val quantidades = lista
            .filter { it.aparencia == 1 || it.aparencia == 2 }
            .groupingBy { it.fk_id_unidade }
            .eachCount()

        val maiorQuantidade = quantidades.values.maxOrNull()
            ?: return emptyList()

        return quantidades
            .filter { it.value == maiorQuantidade }
            .keys
            .toList()
    }

    suspend fun calcularMedias(): List<Pair<String, Double>> {
        val paes = listarPaoDeQueijos()

        return paes
            .groupBy { it.fk_id_unidade }
            .map { (idFilial, lista) ->
                idFilial to lista.map { it.preco }.average()
            }
    }

}