package com.example.p2.view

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p2.ui.theme.Borda
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario

@Composable
fun Estatisticas(
    onVoltarClick: () -> Unit,
    resultadoEstatisticaTelaClick: (destino : String) -> Unit
){
    val estatisticas = listOf(
        Triple("Total de itens", Icons.Default.BarChart, "total_itens"),
        Triple("Pão mais caro", Icons.Default.LocalOffer, "pao_mais_caro"),
        Triple("Ordenar por sabor", Icons.Default.SwapVert, "ordenar_sabor"),
        Triple("Preço médio", Icons.Default.MonetizationOn, "preco_medio"),
        Triple("Maior aroma", Icons.Default.Star, "maior_aroma"),
        Triple("Aparência ruim", Icons.Default.Warning, "aparencia_ruim")
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fundo)
    ) {
        Column(modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally) {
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
                    text = "Estatísticas",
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

            Column(
                modifier = Modifier.fillMaxWidth(0.9f),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                estatisticas.forEach { item ->
                    Button(
                        onClick = {resultadoEstatisticaTelaClick(item.component3())},
                        modifier = Modifier.fillMaxWidth()
                            .height(60.dp),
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
                                horizontalAlignment = Alignment.Start
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                    Icon(
                                        imageVector = item.component2(),
                                        contentDescription = null,
                                        tint = Primaria
                                    )
                                    Text(
                                        text = item.component1(),
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextoPrimario
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.ChevronRight,
                                contentDescription = "Ver detalhes",
                                modifier = Modifier.size(28.dp),
                                tint = Primaria
                            )
                        }
                    }
                }
            }

        }
    }
}
