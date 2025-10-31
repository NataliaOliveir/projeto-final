package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

// Substitua com o ID real da sua imagem no projeto Android (res/drawable/hidra.png)
// Como o arquivo R.java não é visível aqui, estamos simulando a chamada.
// Certifique-se de ter um arquivo 'hidra.png' e 'jardim.png' em 'res/drawable'.

// Definição de Cores
val TopBarColor = Color(0xFFE6EED6)
val BottomBarColor = Color(0xFFD5EDB8)
val PrimaryIconColor = Color(0xFF4B640A)
val CardGreen = Color(0xFFDCE2C7)
val TextColorBlack = Color(0xFF333333)
val ArticleBackground = Color.White

@Composable
fun TelaDicasSolo(navController: NavHostController) {
    Scaffold(
        containerColor = ArticleBackground,
        // PARTE 1: MOVER PARA O TOPO (topBar)
        topBar = { HeaderArtigo(navController) },
        bottomBar = { MyBottomAppBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp)
            ) {
                Text(
                    text = "PREPARANDO O SOLO: O SEGREDO PARA UM JARDIM VIBRANTE",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextColorBlack,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // PARTE 2: INCLUIR IMAGEM COM R.drawable.jardim
                Image(
                    painter = painterResource(id = R.drawable.jardim),
                    contentDescription = "Preparo do Solo",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(bottom = 24.dp),
                    alignment = Alignment.Center
                )

                Text(
                    text = "Um solo bem cuidado é a base para qualquer jardim próspero e cheio de vida. Ele não é apenas o suporte físico para as plantas, mas também a fonte vital de nutrientes e umidade que elas precisam para crescer saudáveis e fortes.",
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    color = TextColorBlack,
                    textAlign = TextAlign.Justify,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = "Ignorar a preparação do solo é como tentar construir uma casa sem uma fundação sólida: os resultados podem ser desanimadores. Mas não se preocupe, preparar o solo não precisa ser uma tarefa complicada.",
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    color = TextColorBlack,
                    textAlign = TextAlign.Justify,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Text(
                    text = "Com algumas dicas simples de adubação e manejo, você pode transformá-lo em um ambiente fértil e acolhedor para suas plantas.",
                    fontSize = 15.sp,
                    lineHeight = 24.sp,
                    color = TextColorBlack,
                    textAlign = TextAlign.Justify,
                    modifier = Modifier.padding(bottom = 32.dp)
                )
            }
        }
    }
}

@Composable
fun HeaderArtigo(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(TopBarColor)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = PrimaryIconColor,
                modifier = Modifier.size(24.dp)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.Center
        ) {
            // PARTE 2: INCLUIR IMAGEM COM R.drawable.hidra
            Image(
                painter = painterResource(id = R.drawable.hidra),
                contentDescription = "Logo Hidratech",
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "HIDRATECH",
                fontWeight = FontWeight.Bold,
                color = PrimaryIconColor,
                fontSize = 16.sp
            )
        }

        IconButton(onClick = {  }) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Pesquisar",
                tint = PrimaryIconColor,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun MyBottomAppBar() {
    BottomAppBar(
        containerColor = BottomBarColor,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {

        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Add, contentDescription = "Adicionar", tint = PrimaryIconColor)
        }

        Row(
            modifier = Modifier.weight(3f),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            BottomBarItem(Icons.Default.Notifications, "Notificações", isSelected = false)
            BottomBarItem(Icons.Default.Home, "Home", isSelected = true)
            BottomBarItem(Icons.Default.Person, "Perfil", isSelected = false)
        }
    }
}

@Composable
fun BottomBarItem(icon: ImageVector, label: String, isSelected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (isSelected) PrimaryIconColor else Color.Gray,
            modifier = Modifier.size(24.dp)
        )
    }
}