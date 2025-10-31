package com.example.hidratech.ui.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController



val PrimaryGreen = Color(0xFF6B8E23)
val BottomBarBackground = Color(0xFFE6EED6)
val TextColorDark = Color(0xFF333333)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HidratechTopAppBar(navController: NavController, titleResource: Int) {
    TopAppBar(
        title = {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = titleResource),
                    contentDescription = "Hidratech Logo",
                    modifier = Modifier.height(30.dp)
                )
            }
        },
        navigationIcon = {

            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
            }
        },
        actions = {

            IconButton(onClick = {  }) {
                Icon(Icons.Filled.Search, contentDescription = "Pesquisar")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}


@Composable
fun BottomNavigationBar(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BottomBarBackground)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {

        IconButton(onClick = { /* TODO: Navegar */ }) {
            Icon(Icons.Filled.Add, contentDescription = "Adicionar", tint = PrimaryGreen)
        }


        IconButton(onClick = { /* TODO: Navegar */ }) {
            Icon(Icons.Filled.Notifications, contentDescription = "Notificações", tint = PrimaryGreen)
        }


        IconButton(onClick = { /* TODO: Navegar */ }) {
            Icon(Icons.Filled.Home, contentDescription = "Início", tint = PrimaryGreen)
        }


        IconButton(onClick = { /* TODO: Navegar */ }) {
            Icon(Icons.Filled.Person, contentDescription = "Perfil", tint = PrimaryGreen)
        }
    }
}