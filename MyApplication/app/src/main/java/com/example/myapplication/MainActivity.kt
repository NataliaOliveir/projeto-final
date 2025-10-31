package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

// Suas telas
import com.example.hidratech.ui.screens.TelaChia
import com.example.hidratech.ui.screens.TelaTomateCereja
import com.example.hidratech.ui.screens.Suculenta
import com.example.hidratech.TelaDicasRegar
import TelaDicasEnergia
import TelaPrincipal


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    // 🚀 Configuração da Navegação Compose
                    NavHost(
                        navController = navController,
                        startDestination = Destinations.TELA_LOGIN,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Destinations.TELA_LOGIN) { TelaLogin(navController) }
                        composable(Destinations.TELA_CADASTRAR) { TelaCadastrar(navController) }
                        composable(Destinations.MINHAS_PLANTAS) { TelaPrincipal(navController) }
                        composable(Destinations.TELA_CHIA) { TelaChia(navController) }
                        composable(Destinations.TELA_TOMATE_CEREJA) { TelaTomateCereja(navController) }
                        composable(Destinations.NOVA_PLANTA) { TelaAdicionar(navController) }
                        composable(Destinations.SUCULENTA) { Suculenta(navController) }
                        composable(Destinations.TELA_DICAS_SOLO) { TelaDicasSolo(navController) }
                        composable(Destinations.TELA_DICAS_ENERGIA) { TelaDicasEnergia(navController) }
                        composable(Destinations.TELA_DICAS_REGAR) { TelaDicasRegar(navController) }
                    }
                }
            }
        }
    }
}

// Funções de teste
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}






















































































































































































































































