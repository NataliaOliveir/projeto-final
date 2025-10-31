package com.example.hidratech.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun NovaPlantaScreen() {
    var nome by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Plantas Ornamentais") }

    Scaffold(
        bottomBar = { BottomNavigationBar() },
        containerColor = Color(0xFFD8E8C1) // Verde claro do fundo
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título
            Text(
                text = "Cadastrar Nova Planta",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E422C)

            )

            Spacer(modifier = Modifier.height(24.dp))

            // Campo Nome
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome") },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(10.dp)),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6D9F48),
                    unfocusedBorderColor = Color(0xFF6D9F48)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campo Tipo
            OutlinedTextField(
                value = categoria,
                onValueChange = { categoria = it },
                label = { Text("Tipo (Categoria)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(10.dp)),
                shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF6D9F48),
                    unfocusedBorderColor = Color(0xFF6D9F48)
                )
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Valores Ideais
            Text(
                text = "Valores Ideais",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2E422C)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ValorCard(icon = Icons.Default.WaterDrop, texto = "60–70%\n(Regar 1–2x/Dia)")
                ValorCard(icon = Icons.Default.WbSunny, texto = "Alta (Sol Pleno)")
                ValorCard(icon = Icons.Default.Thermostat, texto = "18–25°C")
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Botão Cadastrar
            Button(
                onClick = { /* ação de cadastro */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D9F48)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(text = "Cadastrar", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun ValorCard(icon: androidx.compose.ui.graphics.vector.ImageVector, texto: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(100.dp)
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF6D9F48),
            modifier = Modifier.size(30.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = texto,
            fontSize = 12.sp,
            color = Color(0xFF2E422C),
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 5.dp
    ) {
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Add, contentDescription = null, tint = Color(0xFF6D9F48)) }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.List, contentDescription = null, tint = Color(0xFF6D9F48)) }
        )
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = null, tint = Color(0xFF6D9F48)) }
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF6D9F48)) }

            
        )
    }
}
