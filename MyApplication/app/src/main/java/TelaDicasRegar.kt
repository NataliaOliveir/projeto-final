
package com.example.hidratech

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


val PrimaryGreen = Color(0xFF2C7D4D) // Um verde escuro para o logo e ícones
val BackgroundPaleGreen = Color(0xFFC7E0B3) // A cor de fundo da barra de navegação inferior

@Composable
fun TelaDicasRegar(navController: NavHostController) {
    // 1. Estado para o Snackbar (mensagens curtas na parte inferior da tela)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope() // Escopo para lançar a coroutine do Snackbar

    // Scaffold fornece a estrutura básica de UI (AppBar, Snackbar, BottomBar, etc.)
    Scaffold(
        topBar = { HydratechTopAppBar() },
        snackbarHost = { SnackbarHost(snackbarHostState) }, // Define onde o Snackbar aparece
        bottomBar = { HydratechBottomBar(snackbarHostState, scope) },
        containerColor = MaterialTheme.colorScheme.surface // Cor de fundo do conteúdo principal (branco)
    ) { paddingValues ->
        // O conteúdo principal é um Column com rolagem vertical
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()) // Habilita a rolagem do conteúdo
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            ArticleTitle()
            Spacer(modifier = Modifier.height(24.dp))
            IllustrationPlaceholder()
            Spacer(modifier = Modifier.height(24.dp))
            ArticleBody()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HydratechTopAppBar() {
    // Usando CenterAlignedTopAppBar para garantir que o logo fique centralizado
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.WaterDrop,
                    contentDescription = null, // Ícone puramente decorativo
                    tint = PrimaryGreen,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "HIDRATECH",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = { /* Lógica de Navegação: PopBackStack */ }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
            }
        },
        actions = {
            IconButton(onClick = { /* Lógica de Pesquisa */ }) {
                Icon(Icons.Default.Search, contentDescription = "Pesquisar")
            }
        }
    )
}

@Composable
fun HydratechBottomBar(snackbarHostState: SnackbarHostState, scope: CoroutineScope) {

    // Função helper para exibir o snackbar
    fun showSnackbar(message: String) {
        scope.launch {
            // Garante que o snackbar anterior seja descartado antes de mostrar o novo
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    NavigationBar(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        // Usando containerColor para definir o fundo, mais limpo que Modifier.background
        containerColor = BackgroundPaleGreen
    ) {
        // Os itens da barra inferior
        NavigationBarItem(
            selected = false,
            onClick = { showSnackbar("Ação: Adicionar novo item.") },
            icon = { Icon(Icons.Default.Add, contentDescription = "Adicionar") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = PrimaryGreen)
        )
        NavigationBarItem(
            selected = false,
            onClick = { showSnackbar("Ação: Ver notificações.") },
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Notificações") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = PrimaryGreen)
        )
        NavigationBarItem(
            selected = true, // Simula a aba atualmente selecionada (Home)
            onClick = { showSnackbar("Você já está na Home.") },
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = PrimaryGreen)
        )
        NavigationBarItem(
            selected = false,
            onClick = { showSnackbar("Ação: Abrir perfil do usuário.") },
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = PrimaryGreen)
        )
    }
}

@Composable
fun ArticleTitle() {
    Text(
        text = "ENERGIA SOLAR NO JARDIM: CULTIVANDO SUSTENTABILIDADE COM O SOL",
        fontSize = 22.sp,
        fontWeight = FontWeight.Black,
        color = MaterialTheme.colorScheme.onSurface,
        lineHeight = 28.sp, // Melhorando a leitura do título
    )
}

@Composable
fun IllustrationPlaceholder() {
    // Placeholder para a ilustração do painel solar e irrigação
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            // Cor suave de fundo para o placeholder, com cantos arredondados
            .background(Color(0xFFE8F5E9), shape = RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Simulação visual simples da ilustração
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LightMode,
                    contentDescription = null,
                    tint = Color(0xFFFFCC33),
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Icon(
                    Icons.Default.Bolt,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier.size(50.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Ilustração: Painel Solar e Irrigação", color = Color.Gray, fontSize = 14.sp)
        }
    }
}

@Composable
fun ArticleBody() {
    // Conteúdo textual traduzido da imagem
    val paragraph1 = "Aproveitar a luz do sol no seu jardim vai muito além de garantir o crescimento das plantas. Com a crescente busca por soluções sustentáveis, a energia solar surge como uma aliada poderosa, oferecendo benefícios práticos e ecológicos."
    val paragraph2 = "Imagine um sistema que utiliza a energia do sol para irrigar suas plantas, otimizando o uso da água e fortalecendo o desenvolvimento vegetal. Este artigo explora como a energia solar pode ser integrada ao seu espaço verde, transformando-o em um oásis de eficiência e respeito ao meio ambiente."
    val paragraph3 = "Descubra as vantagens e as diversas formas de aplicar essa tecnologia, cultivando não apenas plantas, mas também um futuro mais verde."

    Text(
        text = paragraph1,
        modifier = Modifier.padding(bottom = 16.dp),
        textAlign = TextAlign.Justify,
        lineHeight = 22.sp
    )
    Text(
        text = paragraph2,
        modifier = Modifier.padding(bottom = 16.dp),
        textAlign = TextAlign.Justify,
        lineHeight = 22.sp
    )
    Text(
        text = paragraph3,
        textAlign = TextAlign.Justify,
        lineHeight = 22.sp
    )
}

// Preview para visualização no Android Studio
