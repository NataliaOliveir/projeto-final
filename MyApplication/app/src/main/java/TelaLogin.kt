package com.example.myapplication
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun TelaLogin(navController: NavHostController) {

    val EMAIL_CORRETO = "."
    val SENHA_CORRETA = "."

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var loginInvalido by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD8F0B2))
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = stringResource(id = R.string.app_name),
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Seja Bem-Vindo(a)!",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4B640A)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; loginInvalido = false },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            isError = loginInvalido
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it; loginInvalido = false },
            label = { Text("Senha") },
            singleLine = true,
            // 💡
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            isError = loginInvalido
        )


        if (loginInvalido) {
            Text(
                text = "Email ou senha incorretos.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (email == EMAIL_CORRETO && senha == SENHA_CORRETA) {

                    navController.navigate(Destinations.MINHAS_PLANTAS) {

                        popUpTo(Destinations.TELA_LOGIN) { inclusive = true }
                    }
                } else {

                    loginInvalido = true
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B640A)),

            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("Entrar", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Não tem conta? Plante com a gente!",
            fontSize = 12.sp,
            color = Color(0xFF4B640A),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Cadastrar-se",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4B640A),
            modifier = Modifier.clickable {
                navController.navigate(Destinations.TELA_CADASTRAR)
            }
        )
    }
}