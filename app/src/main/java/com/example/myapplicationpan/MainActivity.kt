package com.example.myapplicationpan


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Navegacion()
        }
    }
}

val aplicaciones = listOf(
    "WhatsApp",
    "BBVA",
    "Pinterest",
    "Snapchat",
    "Roku",
    "Shazam",
    "CapCut",
    "Duolingo"
)

@Composable
fun PantallaUno(navController: NavController) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.montana),
            contentDescription = "Montaña",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "14:13",
                fontSize = 50.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Pantalla de Bloqueo",
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    navController.navigate("Inicio")
                }
            ) {
                Text("Desbloquear")
            }
        }
    }
}

@Composable
fun PantallaDos(navController: NavController) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.imgsnpy),
            contentDescription = "Snoopy",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = "14:16",
                fontSize = 40.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Pantalla de Inicio",
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Text("📞", fontSize = 30.sp)
                Text("📷", fontSize = 30.sp)
                Text("💬", fontSize = 30.sp)
                Text("🎵", fontSize = 30.sp)
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    navController.navigate("Apps")
                }
            ) {
                Text("Ver Aplicaciones")
            }
        }
    }
}

@Composable
fun PantallaTres(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Aplicaciones",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(aplicaciones) { app ->

                Text(
                    text = app,
                    fontSize = 22.sp,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Regresar")
        }
    }
}

@Composable
fun Navegacion() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Bloqueo"
    ) {

        composable("Bloqueo") {
            PantallaUno(navController)
        }

        composable("Inicio") {
            PantallaDos(navController)
        }

        composable("Apps") {
            PantallaTres(navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Navegacion()
}