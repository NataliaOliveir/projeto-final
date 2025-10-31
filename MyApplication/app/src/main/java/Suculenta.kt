package com.example.hidratech.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import androidx.navigation.NavController


@Composable
fun Suculenta(navController: NavController) {




    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDFF5D8))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
            }) {
                Icon(
                    painter = painterResource(id = R.drawable.seta),
                    contentDescription = "Voltar"
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "HIDRATECH",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Imagem da planta
        Image(
            painter = painterResource(id = R.drawable.suculenta), // coloque sua imagem no drawable
            contentDescription = "Suculenta",
            modifier = Modifier
                .size(150.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Nome da planta
        Text(
            text = "Suculenta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Indicadores
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            IndicatorCard("Umidade do Solo", "50%", R.drawable.umidade)
            IndicatorCard("Luminosidade", "Alta", R.drawable.luz)
            IndicatorCard("Temperatura", "20°C", R.drawable.temperatura)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Valores ideais
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text(
                text = "Valores Ideais",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IdealValue("60-70%", "Regar 1x/2 Semanas", R.drawable.regar)
                IdealValue("Alta Luz Indireta", "Intensa", R.drawable.sol)
                IdealValue("18-24°C", "", R.drawable.temp)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botão de irrigar
        Button(
            onClick = { /* ação de irrigar */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text(text = "Irrigar Agora", color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Última Rega: 15/09 às 11:20",
            fontSize = 12.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun IndicatorCard(title: String, value: String, iconRes: Int) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(8.dp)
            .width(100.dp)
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = title,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = title, fontSize = 12.sp, textAlign = TextAlign.Center)
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
fun IdealValue(title: String, subtitle: String, iconRes: Int) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = title,
            modifier = Modifier.size(24.dp)
        )
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.Center)
        if (subtitle.isNotEmpty()) {
            Text(text = subtitle, fontSize = 10.sp, textAlign = TextAlign.Center, color = Color.Gray)
        }
    }
}
