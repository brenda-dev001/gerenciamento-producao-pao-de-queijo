package com.example.p2.view

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.PeopleOutline
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.p2.controller.FilialController
import com.example.p2.controller.PaoController
import com.example.p2.model.Filial
import com.example.p2.model.PaoDeQueijo
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.Purple40
import com.example.p2.ui.theme.Purple80
import com.example.p2.ui.theme.TextoPrimario
import com.example.p2.ui.theme.TextoSecundario
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun ResultadoEstatisticaTela(
    filialController: FilialController,
    paoController: PaoController,
    onVoltarClick: () -> Unit,
    destino: String
){
    var totalPaes by remember { mutableIntStateOf(0) }
    var totalFilais by remember { mutableIntStateOf(0) }
    var listaMaisCaros by remember { mutableStateOf<List<PaoDeQueijo>>(emptyList()) }
    var listaPaesOrdenadaSabor by remember { mutableStateOf<List<PaoDeQueijo>>(emptyList()) }
    var listaMaiorAroma by remember { mutableStateOf<List<PaoDeQueijo>>(emptyList()) }
    var listaPaesPiorAparencia by remember { mutableStateOf<List<String>>(emptyList()) }
    var medias by remember { mutableStateOf<List<Pair<String, Double>>>(emptyList()) }
    var carregando by remember { mutableStateOf(true) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        carregando = true

        when(destino){
            "total_itens" -> try {
                totalPaes = paoController.totalDePaes()
                totalFilais = filialController.totalFiliais()
            }finally {
                carregando = false
            }
            "pao_mais_caro" -> try {
                listaMaisCaros = paoController.paoDeQueijoMaisCaro()
            }finally {
                carregando = false
            }
            "ordenar_sabor" -> try {
                listaPaesOrdenadaSabor = paoController.ordenarPaoMaisGostoso()
            }finally {
                carregando = false
            }
            "preco_medio" -> try {
                medias = paoController.calcularMedias()
            }finally {
                carregando = false
            }
            "maior_aroma" -> try {
                listaMaiorAroma = paoController.paoMaiorAroma()
            }finally {
                carregando = false
            }
            "aparencia_ruim" -> try {
                listaPaesPiorAparencia = paoController.paesComPiorAparencia()
            }finally {
                carregando = false
            }
        }
    }

    Text(text = destino)
    when(destino){
        "total_itens" -> if(carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            TotalItensTela(totalPaes, totalFilais, onVoltarClick)
        }
        "pao_mais_caro" -> if(carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            PaesMaisCaros(listaMaisCaros, onVoltarClick, buscarFilial = {idFilial, res ->
                scope.launch {
                    val filial = filialController.buscarFilialId(idFilial)
                    res(filial)
                }
            })
        }
        "ordenar_sabor" -> if(carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            OrdenarSabor(listaPaesOrdenadaSabor, onVoltarClick)
        }
        "preco_medio" -> if (carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            PrecoMedioUnidades(medias = medias, onVoltarClick = onVoltarClick, buscarFilial = {idFilial, res ->
                scope.launch {
                    val filial = filialController.buscarFilialId(idFilial)
                    res(filial)
                }
            })
        }
        "maior_aroma" -> if(carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            PaoComMaisAroma(listaMaiorAroma, buscarFilial = { idFilial, res ->
                scope.launch {
                    val filial = filialController.buscarFilialId(idFilial)
                    res(filial)
                }
            }, onVoltarClick)
        }
        "aparencia_ruim" -> if (carregando){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primaria
                )
            }
        }else{
            PaesPiorAparencia(listaPaesPiorAparencia = listaPaesPiorAparencia, buscarFilial = { idFilial, res ->
                scope.launch {
                    val filial = filialController.buscarFilialId(idFilial)
                    res(filial)
                }
            }, onVoltarClick)
        }
    }
}

@Composable
private fun TotalItensTela(totalPaes: Int, totalFilial: Int, onVoltarClick: () -> Unit){

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Fundo)
        .verticalScroll(rememberScrollState()),

        ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
        ) {
            Button(onClick = {onVoltarClick()},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextoPrimario
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "icon arrow back"
                )
            }
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Total de itens", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(modifier = Modifier.size(20.dp))

        Column(Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = totalPaes.toString(), fontSize = 19.sp,
                fontWeight = FontWeight.Bold, color = Primaria)
            Spacer(Modifier.size(20.dp))
            Text(text = "Pães cadastrados", fontSize = 17.sp)
            Spacer(Modifier.size(20.dp))
            Column(Modifier
                .fillMaxWidth(.9f)
                .background(color = Cinza, RoundedCornerShape(12.dp))
                .padding(10.dp)
            ) {
                Text(text = "Total de pães em todas as unidades", color = TextoSecundario, fontSize = 17.sp)
            }
        }
        Spacer(modifier = Modifier.size(20.dp))

        Column(Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = totalFilial.toString(), fontSize = 19.sp,
                fontWeight = FontWeight.Bold, color = Primaria)
            Spacer(Modifier.size(20.dp))
            Text(text = "Unidades cadastradas", fontSize = 17.sp)
            Spacer(Modifier.size(20.dp))
            Column(Modifier
                .fillMaxWidth(.9f)
                .background(color = Cinza, RoundedCornerShape(12.dp))
                .padding(10.dp)
            ) {
                Text(text = "Total de unidades", color = TextoSecundario, fontSize = 17.sp)
            }
        }
    }
}

@Composable
private fun PaesMaisCaros(
    listaPaes: List<PaoDeQueijo>, onVoltarClick: () -> Unit,
    buscarFilial: (String, (Filial?) -> Unit) -> Unit
){

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Fundo)
        .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
        ) {
            Button(onClick = { onVoltarClick() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextoPrimario
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "icon arrow back"
                )
            }
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Destaque de valores", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(modifier = Modifier.size(20.dp))

        listaPaes.forEach { pao ->
            key(pao.id) {

                var cidade by remember { mutableStateOf("") }

                LaunchedEffect(pao.fk_id_unidade) {
                    buscarFilial(pao.fk_id_unidade) { filial ->
                        cidade = filial?.cidade ?: "Não encontrada"
                    }
                }

                Column(Modifier
                    .fillMaxWidth(.9f)
                    .background(color = Cinza, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Row() {
                        Text(text = "${pao.nome} -", color = TextoSecundario, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(text = " (${pao.tipo})", color = TextoSecundario, fontSize = 17.sp)
                    }
                    Text(text = "R$ %.2f".format(pao.preco), color = Primaria, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Unidade: ${cidade}", color = TextoSecundario, fontSize = 17.sp)
                }
            }
        }
    }
}

@Composable
private fun OrdenarSabor(listaPaesOrdenadaSabor: List<PaoDeQueijo>, onVoltarClick: () -> Unit){

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Fundo)
        .verticalScroll(rememberScrollState()),

        ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
        ) {
            Button(onClick = {onVoltarClick()},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextoPrimario
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "icon arrow back"
                )
            }
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Melhor sabor", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(modifier = Modifier.size(20.dp))

        Column(Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            listaPaesOrdenadaSabor.forEach {
                Column(Modifier
                    .fillMaxWidth(.9f)
                    .background(color = Cinza, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                ) {
                    Row(Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = it.tipo, color = TextoSecundario, fontSize = 17.sp)
                        Text(text = "${it.sabor}/5", color = Primaria, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun PrecoMedioUnidades(
    medias: List<Pair<String, Double>>,
    onVoltarClick: () -> Unit,
    buscarFilial: (String, (Filial?) -> Unit) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        ) {
            Button(
                onClick = onVoltarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextoPrimario
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Voltar"
                )
            }

            Text(
                text = "Preço médio por unidade",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        HorizontalDivider(thickness = 1.dp, color = Borda)
        Spacer(modifier = Modifier.size(20.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            medias.forEach { (idFilial, media) ->
                key(idFilial) {

                    var cidade by remember(idFilial) {
                        mutableStateOf("Carregando...")
                    }

                    LaunchedEffect(idFilial) {
                        buscarFilial(idFilial) { filial ->
                            cidade = filial?.cidade ?: "Não encontrada!"
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth(.9f)
                            .background(
                                Cinza,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = cidade,
                            color = TextoSecundario,
                            fontSize = 17.sp
                        )

                        Text(
                            text = "R$ %.2f".format(media),
                            color = Primaria,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (medias.isEmpty()) {
                Text("Nenhuma média disponível!")
            }
        }
    }
}


@Composable
private fun PaoComMaisAroma(listaMaiorAroma: List<PaoDeQueijo>,
                            buscarFilial: (String, (Filial?) -> Unit) -> Unit,
                            onVoltarClick: () -> Unit
){
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Fundo)
        .verticalScroll(rememberScrollState()),

        ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
        ) {
            Button(onClick = { onVoltarClick() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = TextoPrimario
                )
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "icon arrow back"
                )
            }
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Maior aroma", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(modifier = Modifier.size(20.dp))

        Column(Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if(!listaMaiorAroma.isEmpty()){

                listaMaiorAroma.forEach { pao ->
                    key(pao.id) {

                        var cidade by remember(pao.fk_id_unidade) { mutableStateOf("Carregando...") }

                        LaunchedEffect(pao.fk_id_unidade) {
                            buscarFilial(pao.fk_id_unidade){ res ->
                                cidade = res?.cidade ?: "Cidade não encontrada!"
                            }
                        }

                        Column(Modifier
                            .fillMaxWidth(.9f)
                            .background(color = Cinza, RoundedCornerShape(12.dp))
                            .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.StarOutline,
                                    contentDescription = null,
                                    tint = Primaria
                                )
                                Text(text = "${pao.aroma}/5", color = Primaria, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                            }
                            Text(text = "${pao.tipo}", color = TextoPrimario, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Filial: $cidade", color = Primaria, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }

                    }

                }
            }else{
                Column(Modifier
                    .fillMaxWidth(.9f)
                    .background(color = Cinza, RoundedCornerShape(12.dp))
                    .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(text = "Nenhum pão de queijo para mostrar!", color = TextoPrimario, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun PaesPiorAparencia(listaPaesPiorAparencia: List<String>,
                              buscarFilial: (String, (Filial?) -> Unit) -> Unit, onVoltarClick: () -> Unit
){
    var mostrarDialogo by remember { mutableStateOf(false) }
    var filialUnidadeDialogo by remember { mutableStateOf<Filial?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Button(
                    onClick = { onVoltarClick() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    ),
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Voltar"
                    )
                }
                Text(
                    text = "Pior aparência",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            HorizontalDivider(
                thickness = 1.dp,
                color = Borda
            )

            Spacer(modifier = Modifier.size(10.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(15.dp),
                contentPadding = PaddingValues(bottom = 90.dp)
            ) {
                items(listaPaesPiorAparencia) { idUnidade ->
                    var filialUnidade by remember { mutableStateOf<Filial?>(null) }

                    LaunchedEffect(Unit) {
                        buscarFilial(idUnidade){ filial ->
                            filialUnidade = filial
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(0.9f)
                    ) {
                        Button(
                            onClick = {
                                filialUnidadeDialogo = filialUnidade
                                mostrarDialogo = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Cinza,
                                contentColor = TextoPrimario
                            ),
                            elevation = ButtonDefaults.buttonElevation(5.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(5.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.Start,
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = "${filialUnidade?.cidade}",
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextoPrimario
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.PeopleOutline,
                                            contentDescription = null,
                                            modifier = Modifier.size(20.dp),
                                            tint = TextoPrimario
                                        )

                                        Spacer(modifier = Modifier.width(10.dp))

                                        Text(
                                            text = "${filialUnidade?.quantFuncionarios} funcionários",
                                            fontSize = 16.sp,
                                            color = TextoPrimario
                                        )
                                    }
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.WorkOutline,
                                            contentDescription = null,
                                            modifier = Modifier.size(20.dp),
                                            tint = TextoPrimario
                                        )

                                        Spacer(modifier = Modifier.width(10.dp))

                                        Text(
                                            text = "${filialUnidade?.prodDiaria} kg/dia",
                                            fontSize = 16.sp,
                                            color = TextoPrimario
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = "Ver detalhes",
                                    modifier = Modifier.size(28.dp),
                                    tint = TextoPrimario
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogo) {
        filialUnidadeDialogo?.let { unidade ->
            Dialog(
                onDismissRequest = {
                    mostrarDialogo = false
                }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color.White,
                            RoundedCornerShape(16.dp)
                        )
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Filial ${unidade.cidade}",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text("Funcionários: ${unidade.quantFuncionarios}")
                    Text("Produção diária: ${unidade.prodDiaria} kg")

                }
            }
        }
    }
}
