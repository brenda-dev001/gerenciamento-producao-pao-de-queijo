package com.example.p2.view

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p2.controller.FilialController
import com.example.p2.model.Filial
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

@Composable
fun AtualizarFilialTela(
    controller: FilialController,
    id: String,
    onVoltarClick : () -> Unit
){

    var cidade by remember { mutableStateOf("") }
    var quantFuncionarios by remember { mutableStateOf("") }
    var prodDiaria by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }

    val scopo = rememberCoroutineScope()
    val contexto = LocalContext.current

    LaunchedEffect(id) {
        val filial = controller.buscarFilialId(id)

        filial?.let {
            cidade = it.cidade
            quantFuncionarios = it.quantFuncionarios.toString()
            prodDiaria = it.prodDiaria.toString()
        }
    }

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
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Nova unidade", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(modifier = Modifier.size(20.dp))

        Column(modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "Cidade", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = cidade,
                onValueChange = { cidade = it },
                placeholder = {Text(text = "Cidade")},
                label = {Text(text = "Digite a cidade")},
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(.9f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primaria,
                    unfocusedBorderColor = Borda,
                    focusedLabelColor = Primaria,
                    cursorColor = Primaria
                )
            )
            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "Quantidade de funcionários",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = quantFuncionarios,
                onValueChange = { quantFuncionarios = it },
                placeholder = {Text(text = "Funcionários")},
                label = {Text(text = "Ex: 10")},
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(.9f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primaria,
                    unfocusedBorderColor = Borda,
                    focusedLabelColor = Primaria,
                    cursorColor = Primaria
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )

            Spacer(modifier = Modifier.size(20.dp))
            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "Produção diária (Kg)",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = prodDiaria,
                onValueChange = { prodDiaria = it },
                placeholder = {Text(text = "Produção")},
                label = {Text(text = "Ex: 480")},
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(.9f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primaria,
                    unfocusedBorderColor = Borda,
                    focusedLabelColor = Primaria,
                    cursorColor = Primaria
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
            )
        }
        Spacer(modifier = Modifier.size(20.dp))
        Column(modifier = Modifier.fillMaxWidth()
            .padding(end = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = {
                if(cidade.isNotEmpty() &&
                    quantFuncionarios.isNotEmpty() &&
                    prodDiaria.isNotEmpty()
                ){
                    val novaQuantidade = quantFuncionarios.toIntOrNull()
                    val novaProducao = prodDiaria.toFloatOrNull()

                    if(novaQuantidade != null && novaProducao != null){
                        val filialAtualizada = Filial(id = id,cidade = cidade.trim(), quantFuncionarios = novaQuantidade,
                            prodDiaria = novaProducao)

                        scopo.launch {
                            try {
                                controller.atualizarFilial(filialAtualizada)
                                mensagem = "Unidade atualizada!"
                                onVoltarClick()
                            } catch (e: CancellationException) {
                                throw e
                            } catch (e: Exception) {
                                Log.e("AtualizarFilialTela", "Erro ao atualizar", e)
                                mensagem = "Erro ao atualizar!"
                            }
                        }
                    }
                }
            },
                modifier = Modifier.fillMaxWidth(.8f),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Fundo,
                ),
                elevation = ButtonDefaults.buttonElevation(3.dp)
            ) {
                Text(text = "Atualizar", fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
        }
        if(mensagem.isNotEmpty()){
            Toast.makeText(contexto, mensagem, Toast.LENGTH_SHORT).show()
            mensagem = ""
        }
    }
}