package com.example.p2.view

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import com.example.p2.controller.PaoController
import com.example.p2.model.PaoDeQueijo
import com.example.p2.model.TipoPaoDeQueijo
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AtualizarPaoDeQueijoTela(
    idPaoDeQueijo: String,
    controller: PaoController,
    onVoltarClick: () -> Unit
){

    var nome by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    val tipos = TipoPaoDeQueijo.entries
    var aroma by remember { mutableStateOf("") }
    var aparencia by remember { mutableStateOf("") }
    var formato by remember { mutableStateOf("") }
    var sabor by remember { mutableStateOf("") }
    var preco by remember { mutableStateOf("") }
    val notas = listOf(1, 2, 3, 4, 5)
    var expandirTipo by remember { mutableStateOf(false) }
    var expandirAroma by remember { mutableStateOf(false) }
    var expandirAparencia by remember { mutableStateOf(false) }
    var expandirFormato by remember { mutableStateOf(false) }
    var expandirSabor by remember { mutableStateOf(false) }
    var mensagem by remember { mutableStateOf("") }
    var paoDeQueijo by remember { mutableStateOf<PaoDeQueijo?>(null) }

    val scopo = rememberCoroutineScope()
    val contexto = LocalContext.current

    LaunchedEffect(idPaoDeQueijo) {
        paoDeQueijo = controller.buscarPaoDeQueijoPorId(idPaoDeQueijo)

        paoDeQueijo?.let {
            nome = it.nome
            tipo = it.tipo
            aroma = it.aroma.toString()
            aparencia = it.aparencia.toString()
            formato = it.formato.toString()
            sabor = it.sabor.toString()
            preco = it.preco.toString()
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
            Text(modifier = Modifier.align(alignment = Alignment.Center),text = "Pão de queijo", fontSize = 20.sp, fontWeight = FontWeight.Bold)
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
                Text(text = "Id da filial", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = paoDeQueijo?.fk_id_unidade.toString(),
                onValueChange = {  },
                placeholder = {Text(text = "Filial")},
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(.9f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primaria,
                    unfocusedBorderColor = Borda,
                    focusedLabelColor = Primaria,
                    cursorColor = Primaria
                ),
                enabled = false
            )
            Spacer(modifier = Modifier.size(20.dp))
            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "Nome", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                placeholder = {Text(text = "Nome")},
                label = {Text(text = "Digite o nome")},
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
                Text(text = "Tipo de pão de queijo",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            ExposedDropdownMenuBox(
                expanded = expandirTipo,
                onExpandedChange = {expandirTipo = it}
            ) {
                OutlinedTextField(
                    value = tipo,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text(text = "Tipo")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expandirTipo
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth(.9f),
                    shape = RoundedCornerShape(20.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandirTipo,
                    onDismissRequest = { expandirTipo = false }
                ) {
                    tipos.forEach { tipoSelecionado ->
                        DropdownMenuItem(
                            text = { Text(tipoSelecionado.toString()) },
                            onClick = {
                                tipo = tipoSelecionado.toString()
                                expandirTipo = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "O quanto está cheiroso?",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            ExposedDropdownMenuBox(
                expanded = expandirAroma,
                onExpandedChange = {expandirAroma = it}
            ) {
                OutlinedTextField(
                    value = aroma,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text(text = "Aroma")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expandirAroma
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth(.9f),
                    shape = RoundedCornerShape(20.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandirAroma,
                    onDismissRequest = { expandirAroma = false }
                ) {
                    notas.forEach { nota ->
                        DropdownMenuItem(
                            text = { Text(nota.toString()) },
                            onClick = {
                                aroma = nota.toString()
                                expandirAroma = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "O quanto está bonito?",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            ExposedDropdownMenuBox(
                expanded = expandirAparencia,
                onExpandedChange = {expandirAparencia = it}
            ) {
                OutlinedTextField(
                    value = aparencia,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text(text = "Aparência")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expandirAparencia
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth(.9f),
                    shape = RoundedCornerShape(20.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandirAparencia,
                    onDismissRequest = { expandirAparencia = false }
                ) {
                    notas.forEach { nota ->
                        DropdownMenuItem(
                            text = { Text(nota.toString()) },
                            onClick = {
                                aparencia = nota.toString()
                                expandirAparencia = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "O quanto está redondo?",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            ExposedDropdownMenuBox(
                expanded = expandirFormato,
                onExpandedChange = {expandirFormato = it}
            ) {
                OutlinedTextField(
                    value = formato,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text(text = "Formato")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expandirFormato
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth(.9f),
                    shape = RoundedCornerShape(20.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandirFormato,
                    onDismissRequest = { expandirFormato = false }
                ) {
                    notas.forEach { nota ->
                        DropdownMenuItem(
                            text = { Text(nota.toString()) },
                            onClick = {
                                formato = nota.toString()
                                expandirFormato = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "O quanto está gostoso?",
                    fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            ExposedDropdownMenuBox(
                expanded = expandirSabor,
                onExpandedChange = {expandirSabor = it}
            ) {
                OutlinedTextField(
                    value = sabor,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text(text = "Formato")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expandirSabor
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth(.9f),
                    shape = RoundedCornerShape(20.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandirSabor,
                    onDismissRequest = { expandirSabor = false }
                ) {
                    notas.forEach { nota ->
                        DropdownMenuItem(
                            text = { Text(nota.toString()) },
                            onClick = {
                                sabor = nota.toString()
                                expandirSabor = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(20.dp))

            Column(Modifier.fillMaxWidth(.9f)) {
                Text(text = "Quanto vale?", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.size(5.dp))
            OutlinedTextField(
                value = preco,
                onValueChange = { preco = it },
                placeholder = {Text(text = "Valor")},
                label = {Text(text = "Digite o valor")},
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(.9f),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Primaria,
                    unfocusedBorderColor = Borda,
                    focusedLabelColor = Primaria,
                    cursorColor = Primaria
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
        }
        Spacer(modifier = Modifier.size(20.dp))
        Column(modifier = Modifier.fillMaxWidth()
            .padding(end = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = {
                if(aroma.isNotEmpty() &&
                    aparencia.isNotEmpty() &&
                    formato.isNotEmpty() &&
                    sabor.isNotEmpty() &&
                    preco.isNotEmpty()
                ){
                    val novoAroma = aroma.toIntOrNull()
                    val novaAparencia = aparencia.toIntOrNull()
                    val novoFormato = formato.toIntOrNull()
                    val novoSabor = sabor.toIntOrNull()
                    val novoPreco = preco.toDoubleOrNull()

                    if(nome.isNotEmpty() && tipo.isNotEmpty() && novoAroma != null
                        && novaAparencia != null && novoFormato != null
                        && novoSabor != null && novoPreco != null)
                    {
                        if (novoPreco > 0.0){
                            val paoDeQueijoAtualizado = PaoDeQueijo(id = idPaoDeQueijo,nome = nome, tipo = tipo, aroma = novoAroma,
                                aparencia = novaAparencia, formato = novoFormato, sabor = novoSabor,
                                preco = novoPreco)

                            scopo.launch {
                                try {
                                    controller.atualizarPaoDeQueijo(paoDeQueijoAtualizado)
                                    mensagem = "Pão de queijo atualizado!"
                                    onVoltarClick()
                                } catch (e: CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    Log.e("AtualizarPaoDeQueijoTela", "Erro ao atualizar", e)
                                    mensagem = "Erro ao atualizar!"
                                }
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