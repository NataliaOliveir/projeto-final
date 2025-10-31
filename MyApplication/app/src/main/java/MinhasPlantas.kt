import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


import com.example.myapplication.Destinations
import com.example.myapplication.R



val DarkGreen = Color(0xFF4B640A)
val LightGreen = Color(0xFFDFF0C2)
val CardGreen = Color(0xFFFFFFFF)


@Composable
fun TelaPrincipal(navController: NavHostController) {
    Scaffold(

        bottomBar = { MyBottomAppBar() },
        containerColor = LightGreen
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TopSection()

            Text(
                text = "Minhas Plantas",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen,
                modifier = Modifier.padding(start = 24.dp, top = 16.dp, bottom = 16.dp)
            )


            PlantsCardsSection(navController)

            Text(
                text = "Dicas e artigos",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkGreen,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp, bottom = 16.dp)
            )


            TipsSection(navController)
        }
    }
}

@Composable
fun TopSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()

            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Spacer(modifier = Modifier.weight(1f))


        Row(verticalAlignment = Alignment.CenterVertically) {


            Image(
                painter = painterResource(id = R.drawable.hidra),
                contentDescription = "Logo Hidratech",
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "HIDRATECH",
                fontWeight = FontWeight.Bold,
                color = DarkGreen,
                fontSize = 18.sp
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.width(24.dp))
    }
}

@Composable
fun PlantsCardsSection(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PlantCard(
            title = "Tomate Cereja",
            status = "Solo seco",
            statusColor = Color(0xFFFDD835),
            imageResId = R.drawable.tomate,

            onCardClick = { navController.navigate(Destinations.TELA_TOMATE_CEREJA) }
        )

        PlantCard(
            title = "Chia",
            status = "Umidade ideal",
            statusColor = Color(0xFF66BB6A),
            imageResId = R.drawable.chia,

            onCardClick = { navController.navigate(Destinations.TELA_CHIA) }
        )

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Ir para Tela de Adicionar",
            tint = DarkGreen,
            modifier = Modifier
                .size(40.dp)
                .clickable {

                    navController.navigate(Destinations.TELA_ADICIONAR)
                }
        )
    }
}


@Composable
fun PlantCard(
    title: String,
    status: String,
    statusColor: Color,
    imageResId: Int,

    onCardClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = CardGreen),
        modifier = Modifier
            .width(150.dp)
            .height(180.dp)

            .clickable(onClick = onCardClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = title,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )


            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontWeight = FontWeight.SemiBold, color = DarkGreen)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = status,
                fontSize = 12.sp,
                color = Color.White,
                modifier = Modifier
                    .background(statusColor, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}


@Composable
fun TipsSection(navController: NavHostController) {
    Column(
        modifier = Modifier.padding(horizontal = 24.dp),

        verticalArrangement = Arrangement.spacedBy(8.dp)

    ) {
        TipItem(
            title = "Preparando o Solo",
            description = "Um solo bem cuidado é essencial. Descubra formas simples de adubar e deixá-lo fértil.",
            iconResId = R.drawable.image1,

            onClick = { navController.navigate(Destinations.TELA_DICAS_SOLO) }
        )
        TipItem(
            title = "Energia Solar no Jardim",
            description = "Aproveite a luz do sol! Veja como a energia solar apoia a irrigação e fortalece as plantas.",
            iconResId = R.drawable.image2,

            onClick = { navController.navigate(Destinations.TELA_DICAS_ENERGIA) }
        )
        TipItem(
            title = "Dicas de Rega",
            description = "A água faz diferença. Saiba como evitar o excesso ou a falta de umidade no solo.",
            iconResId = R.drawable.image3,

            onClick = { navController.navigate(Destinations.TELA_DICAS_REGAR) }
        )
    }
}

@Composable
fun TipItem(title: String, description: String, iconResId: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(id = iconResId),
            contentDescription = title,
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(CardGreen)
                .padding(4.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))


        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.Bold, color = DarkGreen, fontSize = 16.sp)
            Text(text = description, color = Color.Gray, fontSize = 12.sp, maxLines = 2)
        }


        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Abrir",
            tint = Color.Gray,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun MyBottomAppBar() {

    BottomAppBar(
        containerColor = Color.White,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {

        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Add, contentDescription = "Adicionar", tint = DarkGreen)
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
            tint = if (isSelected) DarkGreen else Color.Gray,

            modifier = Modifier.size(24.dp)
        )
    }
}
