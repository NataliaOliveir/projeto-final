package com.example.myapplication // Use seu pacote real

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Destinations
import com.example.myapplication.R

@Composable
fun TelaAdicionar(
    navController: NavController
) {
    val DarkGreen = Color(0xFF2E5B22)
    val LightGreenBg = Color(0xFFDFF0C2)
    val StatusGreen = Color(0xFF7CC36B)

    Scaffold(
        bottomBar = { BottomNavigationBar() }, // Linha 35 (Agora resolvida, pois a função está abaixo ou foi importada)
        containerColor = LightGreenBg
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding())
                .padding(horizontal = 16.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = DarkGreen,
                    modifier = Modifier.clickable { navController.popBackStack() }
                )
                Spacer(modifier = Modifier.weight(1f))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.hidra),
                        contentDescription = "Logo Hidratech",
                        modifier = Modifier.height(24.dp)
                    )

                    Text(
                        text = "HIDRATECH",
                        color = DarkGreen,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))
            }


            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Minhas Plantas",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = DarkGreen
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .height(150.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp)
                            .clickable {
                                navController.navigate(Destinations.SUCULENTA)
                            },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.sedum),
                            contentDescription = "Sedum",
                            modifier = Modifier.size(80.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Sedum", fontWeight = FontWeight.Bold, color = DarkGreen)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Solo encharcado",
                            color = Color.White,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .background(StatusGreen, RoundedCornerShape(12.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .height(150.dp)
                        .clickable { navController.navigate(Destinations.TELA_ADICIONAR) }
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = "Adicionar planta",
                                tint = DarkGreen,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Adicionar Planta",
                                color = DarkGreen,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Dicas e artigos",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = DarkGreen
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                item {
                    ArticleItem( // Linha 181 (Agora resolvida)
                        title = "Preparando o Solo",
                        description = "Um solo bem cuidado é essencial. Descubra formas simples de adubar e deixá-lo fértil.",
                        icon = R.drawable.jardim
                    )
                }
                item {
                    ArticleItem( // Linha 188 (Agora resolvida)
                        title = "Energia Solar no Jardim",
                        description = "Aprenda sobre o uso de energia solar e como ela apoia a irrigação e fortalece as plantas.",
                        icon = R.drawable.energia
                    )
                }
                item {
                    ArticleItem( // Linha 195 (Agora resolvida)
                        title = "Dicas de Rega",
                        description = "A água faz diferença. Saiba excessos ou falta de irrigação.",
                        icon = R.drawable.dica
                    )
                }
            }
        }
    }
}


// --- Componentes que estavam faltando no arquivo ---

@Composable
fun ArticleItem(title: String, description: String, icon: Int) {
    val DarkGreen = Color(0xFF2E5B22)
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkGreen)
                Text(text = description, fontSize = 13.sp, color = Color.Gray)
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Abrir artigo",
                tint = DarkGreen
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Add, contentDescription = "Adicionar") },
            label = { Text("") },
            selected = false,
            onClick = {} // Ação vazia (sem navegação)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Notificações") },
            label = { Text("") },
            selected = false,
            onClick = {} // Ação vazia (sem navegação)
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            label = { Text("") },
            selected = false,
            onClick = {} // Ação vazia (sem navegação)
        )
    }
}