package com.example.p2.view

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.p2.ui.theme.Cinza
import com.example.p2.ui.theme.Fundo
import com.example.p2.ui.theme.Primaria
import com.example.p2.ui.theme.TextoPrimario
import com.example.p2.ui.theme.TextoSecundario

@Composable
fun TelaInicial(
    onUnidadesClick: () -> Unit,
    onEstatisticasClick: () -> Unit
){

    Box(modifier = Modifier.fillMaxSize()
        .background(color = Fundo)
    ){
            Box(modifier = Modifier.align(alignment = Alignment.CenterEnd)
                .width(150.dp)
                .height(150.dp)
                .rotate(45f)
                .offset(y = -110.dp)
                .background(color = Cinza)) {

            }
            Box(modifier = Modifier
                .align(Alignment.BottomEnd)
                .width(310.dp)
                .height(120.dp)
                .rotate(-30f)
                .offset(x = 50.dp, y = 70.dp)
                .background(Cinza.copy(alpha = 0.9f))
            )

        Column(Modifier.fillMaxWidth(.8f)
            .align(alignment = Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Tradição", fontSize = 50.sp,
                fontWeight = FontWeight.W900)
            Text(text = "de Minas", fontSize = 50.sp,
                fontWeight = FontWeight.W900)
            Text(text = "Gestão de pães de queijo", fontSize = 17.sp,
                color = TextoSecundario)
            Spacer(Modifier.size(20.dp))
            Button(onClick = {onUnidadesClick()},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Primaria
                ),
                shape = ShapeDefaults.Small,
                modifier = Modifier.fillMaxWidth(.7f)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Business,
                        contentDescription = null
                    )
                    Text(text = "Unidades")
                }
            }
            Button(onClick = {onEstatisticasClick()},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Primaria
                ),
                shape = ShapeDefaults.Small,
                modifier = Modifier.fillMaxWidth(.7f)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.BarChart,
                        contentDescription = null
                    )
                    Text(text = "Estatísticas")
                }
            }
        }


    }
}
