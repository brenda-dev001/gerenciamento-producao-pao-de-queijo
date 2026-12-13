
package com.example.p2.view

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.PeopleOutline
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.p2.controller.FilialController
import com.example.p2.model.Filial
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
fun FilialTela(
    controller: FilialController,
    onVoltarClick: () -> Unit,
    onInserirClick: () -> Unit,
    onAtualizarClick: (Filial) -> Unit,
    onPaoDeQueijoClick: (Filial) -> Unit
) {
    var listaUnidades by remember { mutableStateOf<List<Filial>>(emptyList()) }
    var filialUnidade by remember { mutableStateOf<Filial?>(null) }
    var mostrarDialogo by remember { mutableStateOf(false) }
    var mensagem by remember { mutableStateOf("") }
    val contexto = LocalContext.current
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        listaUnidades = controller.listarFiliais()
    }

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
                    onClick = onVoltarClick,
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
                    text = "Unidades",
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
                items(listaUnidades) { unidade ->
                    Column(
                        modifier = Modifier.fillMaxWidth(0.9f)
                    ) {
                        Button(
                            onClick = {
                                filialUnidade = unidade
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
                                        text = unidade.cidade,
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
                                            text = "${unidade.quantFuncionarios} funcionários",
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
                                            text = "${unidade.prodDiaria} kg/dia",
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
        Button(
            onClick = onInserirClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .size(56.dp),
            shape = CircleShape,
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Primaria
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Adicionar filial",
                modifier = Modifier.size(28.dp)
            )
        }
    }

    if (mostrarDialogo) {
        filialUnidade?.let { unidade ->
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

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(
                            onClick = {
                                mostrarDialogo = false
                                filialUnidade?.let { onPaoDeQueijoClick(it) }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Black,
                                contentColor = Color.White
                            )
                        ) {
                            Text("Pães")
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = {
                                filialUnidade?.let { onAtualizarClick(it) }
                                mostrarDialogo = false
                            },
                            border = BorderStroke(1.dp, Color.Black),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color.Black
                            )
                        ) {
                            Text("Editar")
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = {
                                scope.launch {
                                    try {
                                        filialUnidade?.let {
                                            controller.deletarFilial(it.id)
                                        }
                                        listaUnidades = controller.listarFiliais()
                                        mostrarDialogo = false
                                        mensagem = "Filial excluída!"
                                    }catch (e: CancellationException){
                                        throw e
                                    } catch (e: IllegalArgumentException){
                                        mensagem = e.message ?: "Não foi possivel excluir!"
                                    }catch (e: Exception){
                                        Log.e("FilialTela", "Erro ao excluir!", e)
                                        mensagem = "Erro ao excluir!"
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Primaria,
                                contentColor = Fundo
                            )
                        ) {
                            Text("Excluir")
                        }
                    }
                }
            }
        }
    }
    if(mensagem.isNotEmpty()){
        Toast.makeText(contexto, mensagem, Toast.LENGTH_SHORT).show()
        mensagem = ""
    }
}
