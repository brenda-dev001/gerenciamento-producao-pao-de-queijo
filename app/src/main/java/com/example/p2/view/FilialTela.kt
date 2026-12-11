package com.example.p2.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.PeopleOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario

@Composable
fun FilialScreen(){

    var unidade by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Fundo),
    ) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
        ) {
            Button(onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Black
                )) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = ""
                )
            }
            Text(modifier = Modifier.align(alignment = Alignment.Center),
                text = "Unidades", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        }
        HorizontalDivider(
            thickness = 1.dp,
            color = Borda
        )
        Spacer(Modifier.size(10.dp))
        Column(modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = unidade,
                onValueChange = { unidade = it },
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
                ),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = ""
                    )
                }
            )
        }
        Spacer(modifier = Modifier.size(10.dp))
        Column(modifier = Modifier.fillMaxWidth(.9f)
            .fillMaxHeight(.9f)
            .align(alignment = Alignment.CenterHorizontally)
        ) {
            Button(onClick = {},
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
                        text = "Uberaba",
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
                            text = "12 funcionários",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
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
                            text = "480 kg/dia",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Normal,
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
        Column(Modifier.fillMaxWidth()
            .padding(5.dp),
            horizontalAlignment = Alignment.End
        ) {
            Button(onClick = {},
                modifier = Modifier.size(56.dp),
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Primaria
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Adicionar",
                    modifier = Modifier.size(28.dp)
                )
            }
        }

    }
}

@Preview
@Composable
private fun FilialScreenPreview(){
    FilialScreen()
}
