package com.example.hidratech.ui.screens

import androidx.compose.foundation.Image

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.R

val LightGreen = Color(0xFFD8F0B2)
val DarkGreen = Color(0xFF4B640A)
val CardGreen = Color(0xFFEAF5D8)
val AccentGreen = Color(0xFF8BC34A)
val StatusGreen = Color(0xFF66BB6A)

@Composable
fun TelaChia(navController: NavHostController) {
    Scaffold(
        containerColor = LightGreen
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = DarkGreen,
                    modifier = Modifier.clickable { navController.popBackStack() }
                )
                Spacer(modifier = Modifier.weight(1f))


                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.hidra),
                        contentDescription = "Logo Hidratech",
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "HIDRATECH",
                        fontWeight = FontWeight.Bold,
                        color = DarkGreen,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.size(24.dp))
            }

            Text(
                text = "Chia",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DarkGreen,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Image(
                    painter = painterResource(id = R.drawable.chia),
                    contentDescription = "Chia Seeds",
                    modifier = Modifier
                        .size(200.dp)
                        .padding(end = 16.dp)
                        .align(Alignment.Top)
                )


                Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                    StatusCard(iconRes = R.drawable.regar, label = "Umidade Do Solo", value = "70%", color = DarkGreen) // Usando DarkGreen para o texto
                    StatusCard(iconRes = R.drawable.sol, label = "Luminosidade", value = "Alta", color = DarkGreen) // Usando DarkGreen para o texto
                    StatusCard(iconRes = R.drawable.temp, label = "Temperatura", value = "22°C", color = DarkGreen) // Usando DarkGreen para o texto
                }
            }

            Spacer(modifier = Modifier.height(32.dp))


            Text(
                text = "Valores Ideais",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                IdealValueItem(iconRes = R.drawable.umidade, range = "50-70%", detail = "(Regar 1-2x/Semana)")
                IdealValueItem(iconRes = R.drawable.luz, range = "Alta (Sol Direto)", detail = "")
                IdealValueItem(iconRes = R.drawable.temperatura, range = "15 - 30°C", detail = "")
            }

            Spacer(modifier = Modifier.height(32.dp))


            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text(text = "Irrigar Agora", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            }

            Text(
                text = "Última Rega: 02/10 Às 17:40",
                fontSize = 12.sp,
                color = DarkGreen.copy(alpha = 0.7f),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 8.dp)
            )
        }
    }
}



@Composable
fun StatusCard(iconRes: Int, label: String, value: String, color: Color) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), // ✅ Card agora é branca
        modifier = Modifier.width(200.dp)
    ) {
        Row(

            modifier = Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {

                Text(text = label, fontSize = 12.sp, color = DarkGreen.copy(alpha = 0.8f))
                Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = DarkGreen)
            }
        }
    }
}

@Composable
fun IdealValueItem(iconRes: Int, range: String, detail: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = range, fontSize = 13.sp, color = DarkGreen, fontWeight = FontWeight.SemiBold)
        if (detail.isNotEmpty()) {
            Text(text = detail, fontSize = 10.sp, color = Color.Gray)
        }
    }
}