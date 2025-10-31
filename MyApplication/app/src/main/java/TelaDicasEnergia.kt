import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.horizontalScroll // NOVO: Import para scroll horizontal
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.* import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.BottomBarColor
import com.example.myapplication.PrimaryIconColor
import com.example.myapplication.R
import com.example.myapplication.TextColorBlack
import com.example.myapplication.TopBarColor


data class Flashcard(
    val frente: String,
    val verso: String
)

val flashcardsData = listOf(
    Flashcard(frente = "Além do Crescimento das Plantas", verso = "Aproveitar a luz do sol no jardim vai além de garantir o crescimento das plantas."),
    Flashcard(frente = "Energia Solar no Jardim", verso = "Surge como uma aliada poderosa na crescente busca por soluções sustentáveis, oferecendo benefícios práticos e ecológicos."),
    Flashcard(frente = "Exemplo de Sistema Solar", verso = "Um sistema que utiliza a energia do sol para irrigar as plantas, otimizando o uso da água e fortalecendo o desenvolvimento vegetal."),
    Flashcard(frente = "O Propósito do Artigo", verso = "Explorar como a energia solar pode ser integrada ao espaço verde, transformando-o em um oásis de eficiência e respeito ao meio ambiente."),
    Flashcard(frente = "O que o Leitor Irá Descobrir", verso = "As vantagens e as diversas formas de aplicar essa tecnologia, cultivando um futuro mais verde.")
)

// NOVO NOME para evitar conflito de propósito. Se você quiser que o item preencha a largura, use o FlashcardItem original.
@Composable
fun FlashcardItemHorizontal(flashcard: Flashcard) {
    var isFlipped by remember { mutableStateOf(false) }

    ElevatedCard(
        modifier = Modifier
            // CHAVE: Define uma largura para o carrossel funcionar
            .width(320.dp)
            .padding(vertical = 8.dp)
            .clickable { isFlipped = !isFlipped },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize()
                .align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = if (isFlipped) "VERSO (Detalhe):" else "FRENTE (Tópico):",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isFlipped) flashcard.verso else flashcard.frente,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Justify
            )
        }
    }
}
// --- FIM das Estruturas de Dados e Componentes de Flashcard ---


@Composable
fun TelaDicasEnergia(navController: NavHostController) {
    // Scaffold fornece a estrutura básica de UI (TopBar, Content, BottomBar)
    Scaffold(
        topBar = { ArticleTopBar(navController) },
        // Removi a chamada bottomBar = { MyBottomAppBarDicas() } pois a função não estava definida.
        content = { padding ->
            // Passa o padding do Scaffold para o conteúdo
            ModeloArtigoContent(Modifier.padding(padding))
        }
    )
}

@Composable
fun ArticleTopBar(navController: NavHostController) {
    // ... (Mantido sem alteração)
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
fun ModeloArtigoContent(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(scrollState)
    ) {
        Spacer(modifier = Modifier.height(1.dp))

        // --- Título do Artigo ---
        Text(
            text = "Energia Solar no Jardim: Cultivando Sustentabilidade com o Sol",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 28.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )
        // Imagem do Artigo
        Image(
            painter = painterResource(id = R.drawable.placasolar),
            contentDescription = "Placa Solar",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(bottom = 24.dp),
            alignment = Alignment.Center
        )

        // --- NOVO CONTEÚDO: LISTA DE FLASHCARDS (CARROSSEL) ---


        // CONTAINER PARA O SCROLL HORIZONTAL
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()) // CHAVE: Habilita o scroll horizontal
                .padding(bottom = 16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp) // Espaço entre os cards
            ) {
                // Spacer inicial para alinhamento
                Spacer(modifier = Modifier.width(0.dp))

                // Itera sobre a lista de dados e cria um FlashcardItem para cada um
                flashcardsData.forEach { card ->
                    FlashcardItemHorizontal(flashcard = card) // Usando a versão horizontal
                }

                // Spacer final para espaçamento correto
                Spacer(modifier = Modifier.width(8.dp))
            }
        }
        // --- FIM DO NOVO CONTEÚDO ---

        Spacer(modifier = Modifier.height(32.dp))
    }
}


@Composable
fun ArticleParagraph(text: String) {
    Text(
        text = text,
        fontSize = 16.sp,
        color = Color.DarkGray
    )
    Spacer(modifier = Modifier.height(16.dp))
}

// Se você precisar da barra inferior, defina-a aqui:
/*
@Composable
fun MyBottomAppBarDicas() {
    // Definição da BottomAppBar aqui
}
*/