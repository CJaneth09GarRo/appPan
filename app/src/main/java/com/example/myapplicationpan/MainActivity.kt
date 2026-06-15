package com.example.myapplicationpan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.FlashlightOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.SwitchCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shop
import androidx.compose.material.icons.filled.VolumeUp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

// ─────────────────────────────────────────────────────────────────────────────
// Data class y enum para la calculadora
// ─────────────────────────────────────────────────────────────────────────────
data class Botones(
    val id: Int,
    val rotulo: String,
    val tipo: TipoBoton = TipoBoton.NUMERO
)

enum class TipoBoton { NUMERO, OPERADOR, ESPECIAL, IGUAL }

val filasCalculadora: List<List<Botones>> = listOf(
    listOf(
        Botones(1,  "AC",  TipoBoton.ESPECIAL),
        Botones(2,  "%",   TipoBoton.ESPECIAL),
        Botones(3,  "⌫",   TipoBoton.ESPECIAL),
        Botones(4,  "÷",   TipoBoton.OPERADOR)
    ),
    listOf(
        Botones(5,  "7"),
        Botones(6,  "8"),
        Botones(7,  "9"),
        Botones(8,  "×",   TipoBoton.OPERADOR)
    ),
    listOf(
        Botones(9,  "4"),
        Botones(10, "5"),
        Botones(11, "6"),
        Botones(12, "−",   TipoBoton.OPERADOR)
    ),
    listOf(
        Botones(13, "1"),
        Botones(14, "2"),
        Botones(15, "3"),
        Botones(16, "+",   TipoBoton.OPERADOR)
    ),
    listOf(
        Botones(17, "00"),
        Botones(18, "0"),
        Botones(19, "."),
        Botones(20, "=",   TipoBoton.IGUAL)
    )
)

val ColorFondo       = Color(0xFFE8E8E8)
val ColorBtnNormal   = Color(0xFFFFFFFF)
val ColorBtnEspecial = Color(0xFFD4D4D4)
val ColorBtnIgual    = Color(0xFF8B9A5B)

// ─────────────────────────────────────────────────────────────────────────────
// MainActivity
// ─────────────────────────────────────────────────────────────────────────────
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { Navegacion() }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PANTALLA BLOQUEO
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PantallaBloqueo(navController: NavController) {

    var bloqueado by remember { mutableStateOf(true) }
    var horaActual by remember { mutableStateOf("") }
    var fechaActual by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        while (true) {
            val ahora = Calendar.getInstance()
            horaActual = String.format(
                Locale.getDefault(),
                "%02d:%02d",
                ahora.get(Calendar.HOUR_OF_DAY),
                ahora.get(Calendar.MINUTE)
            )
            fechaActual = SimpleDateFormat(
                "EEE d 'de' MMM", Locale("es")
            ).format(ahora.time)
            delay(1000L)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.montana),
            contentDescription = "Montaña",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.25f))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "TELCEL",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                listOf(8.dp, 12.dp, 16.dp, 20.dp, 24.dp).forEachIndexed { index, altura ->
                    Box(
                        modifier = Modifier
                            .width(5.dp)
                            .height(altura)
                            .background(
                                color = if (index < 4) Color.White
                                else Color.White.copy(alpha = 0.4f),
                                shape = RoundedCornerShape(50)
                            )
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Breathe",
                fontSize = 48.sp,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
                color = Color.White.copy(alpha = 0.85f)
            )
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = fechaActual, fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Light)
            Text(text = horaActual, fontSize = 80.sp, color = Color.White, fontWeight = FontWeight.Thin, letterSpacing = 4.sp)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 50.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    if (bloqueado) bloqueado = false
                    else navController.navigate("Principal")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.25f)
                ),
                border = BorderStroke(1.dp, Color.White),
                shape = RoundedCornerShape(50)
            ) {
                Icon(
                    imageVector = if (bloqueado) Icons.Default.Lock else Icons.Default.LockOpen,
                    contentDescription = if (bloqueado) "Bloqueado" else "Desbloqueado",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (bloqueado) "Desbloquear" else "Abrir",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.2f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(imageVector = Icons.Default.FlashlightOn, contentDescription = "Linterna", tint = Color.White, modifier = Modifier.size(28.dp))
                }
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.2f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(imageVector = Icons.Default.CameraAlt, contentDescription = "Camara", tint = Color.White, modifier = Modifier.size(28.dp))
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PAGER PRINCIPAL — 3 páginas deslizables
//   0 → PaginaDuolingo   (lo primero al desbloquear)
//   1 → PaginaAccesosDirectos
//   2 → PaginaRoku
// ─────────────────────────────────────────────────────────────────────────────
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PantallaPrincipal(navController: NavController) {

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount   = { 3 }
    )

    Box(modifier = Modifier.fillMaxSize()) {

        HorizontalPager(
            state    = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { pagina ->
            when (pagina) {
                0 -> PaginaDuolingo()
                1 -> PaginaAccesosDirectos(navController)
                2 -> PaginaRoku()
            }
        }

        // Puntitos indicadores centrados al fondo
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(3) { index ->
                val activo = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .size(if (activo) 10.dp else 7.dp)
                        .background(
                            color = if (activo) Color.White else Color.White.copy(alpha = 0.40f),
                            shape = CircleShape
                        )
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 0 — Duolingo
// Fondo: imgsnpy | Encima: fecha arriba, hora, imagen duolingo.jpg abajo
// ───────────────────────────────────────────────────────────────────────────
@Composable
fun PaginaDuolingo() {

    var horaActual  by remember { mutableStateOf("") }
    var fechaActual by remember { mutableStateOf("") }

    val context = LocalContext.current   // ← AGREGAR ESTA LÍNEA


    LaunchedEffect(Unit) {
        while (true) {
            val ahora = Calendar.getInstance()
            horaActual = String.format(
                Locale.getDefault(), "%02d:%02d",
                ahora.get(Calendar.HOUR_OF_DAY),
                ahora.get(Calendar.MINUTE)
            )
            fechaActual = SimpleDateFormat(
                "EEEE, d 'de' MMMM", Locale("es")
            ).format(ahora.time)
            delay(1000L)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter            = painterResource(id = R.drawable.imgsnpy),
            contentDescription = "Fondo Snoopy",
            modifier           = Modifier.fillMaxSize(),
            contentScale       = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp)
                .padding(top = 36.dp, bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Bloque superior: fecha + hora
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text       = fechaActual,
                    fontSize   = 16.sp,
                    color      = Color.Black.copy(alpha = 0.80f),
                    fontWeight = FontWeight.Light,
                    textAlign  = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text          = horaActual,
                    fontSize      = 72.sp,
                    color         = Color.White,
                    fontWeight    = FontWeight.Thin,
                    letterSpacing = 4.sp,
                    textAlign     = TextAlign.Center
                )
            }

            // Bloque medio: buscador Google
            OutlinedButton(
                {
                    val intent = Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com"))
                    context.startActivity(intent)
                }, Modifier
                    .fillMaxWidth(0.90f)
                    .height(50.dp), shape  = RoundedCornerShape(30.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.40f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White.copy(alpha = 0.12f)
                )
            ) {
                Row(
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    // Letras "G" con color google
                    Text("G", color = Color(0xFF4285F4), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("o", color = Color(0xFFEA4335), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("o", color = Color(0xFFFBBC05), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("g", color = Color(0xFF4285F4), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("l", color = Color(0xFF34A853), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("e", color = Color(0xFFEA4335), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(10.dp))
                    Icon(
                        imageVector        = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint               = Color.White.copy(alpha = 0.70f),
                        modifier           = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

// Imagen Duolingo abajo (sin cambios)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text          = "Mi racha",
                    fontSize      = 13.sp,
                    color         = Color.White.copy(alpha = 0.60f),
                    fontWeight    = FontWeight.Light,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Image(
                    painter            = painterResource(id = R.drawable.duolingo),
                    contentDescription = "Racha Duolingo",
                    modifier           = Modifier
                        .fillMaxWidth(0.72f)
                        .clip(RoundedCornerShape(24.dp)),
                    contentScale       = ContentScale.Fit
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 1 — Accesos Directos
// Fondo: imgsnpy | Botones con vector assets: Calculate, Phone, CameraAlt
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PaginaAccesosDirectos(navController: NavController) {

    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter            = painterResource(id = R.drawable.imgsnpy),
            contentDescription = "Fondo Snoopy",
            modifier           = Modifier.fillMaxSize(),
            contentScale       = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.50f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text          = " ",
                fontSize      = 26.sp,
                color         = Color.White,
                fontWeight    = FontWeight.SemiBold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // ── Cuadrícula de 2 columnas ──────────────────────────────
            LazyVerticalGrid(
                columns            = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement   = Arrangement.spacedBy(16.dp),
                modifier           = Modifier.fillMaxWidth()
            ) {
                item {
                    BotonAcceso(
                        label  = "Calculadora",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.Calculate,
                                contentDescription = "Calculadora",
                                tint               = Color.White,
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        onClick = { navController.navigate("Calculadora") }
                    )
                }
                item {
                    BotonAcceso(
                        label  = "Llamada",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.Phone,
                                contentDescription = "Llamada",
                                tint               = Color.White,
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        // En PaginaAccesosDirectos, botón Llamada:
                        onClick = { navController.navigate("Llamada") }
                    )
                }
                item {
                    BotonAcceso(
                        label  = "Cámara",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.CameraAlt,
                                contentDescription = "Cámara",
                                tint               = Color.White,
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        onClick = { navController.navigate("Camara") }
                    )
                }

                // Agrega más item { BotonAcceso(...) } aquí fácilmente

                // YouTube
                item {
                    BotonAcceso(
                        label  = "YouTube",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.PlayArrow,
                                contentDescription = "YouTube",
                                tint               = Color(0xFFFF0000),
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW,
                                Uri.parse("vnd.youtube://"))
                                .apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
                            try { context.startActivity(intent) }
                            catch (e: Exception) {
                                context.startActivity(Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://www.youtube.com")))
                            }
                        }
                    )
                }

// Play Store
                item {
                    BotonAcceso(
                        label  = "Play Store",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.Shop,
                                contentDescription = "Play Store",
                                tint               = Color(0xFF00C853),
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW,
                                Uri.parse("market://search?q=apps"))
                            try { context.startActivity(intent) }
                            catch (e: Exception) {
                                context.startActivity(Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://play.google.com/store")))
                            }
                        }
                    )
                }

// Classroom
                item {
                    BotonAcceso(
                        label  = "Classroom",
                        icono  = {
                            Icon(
                                imageVector        = Icons.Default.School,
                                contentDescription = "Classroom",
                                tint               = Color(0xFF1A73E8),
                                modifier           = Modifier.size(36.dp)
                            )
                        },
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW,
                                Uri.parse("https://classroom.google.com"))
                            context.startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

// ── Botón cuadrado reutilizable ───────────────────────────────────────────────
@Composable
fun BotonAcceso(
    label  : String,
    icono  : @Composable () -> Unit,
    onClick: () -> Unit
) {
    Button(
        onClick  = onClick,
        modifier = Modifier
            .aspectRatio(1f)          // fuerza forma cuadrada
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        ),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.55f)),
        shape  = RoundedCornerShape(18.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier            = Modifier.fillMaxSize()
        ) {
            icono()
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text       = label,
                color      = Color.White,
                fontSize   = 15.sp,
                fontWeight = FontWeight.Medium,
                textAlign  = TextAlign.Center
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 2 — Roku
// Fondo: imgsnpy | Encima: imagen roku.jpg con proporción 16:9
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PaginaRoku() {

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter            = painterResource(id = R.drawable.imgsnpy),
            contentDescription = "Fondo Snoopy",
            modifier           = Modifier.fillMaxSize(),
            contentScale       = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.42f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp)
                .padding(bottom = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text          = "Roku",
                fontSize      = 14.sp,
                color         = Color.White.copy(alpha = 0.60f),
                fontWeight    = FontWeight.Light,
                letterSpacing = 3.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter            = painterResource(id = R.drawable.roku),
                contentDescription = "Roku",
                modifier           = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(20.dp)),
                contentScale       = ContentScale.Crop
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// CALCULADORA FUNCIONAL
// Barra superior con ArrowBack ←
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PantallaCalculadora(navController: NavController) {

    var display      by remember { mutableStateOf("0") }
    var operando1    by remember { mutableStateOf("") }
    var operador     by remember { mutableStateOf("") }
    var nuevaEntrada by remember { mutableStateOf(true) }

    fun calcular(): String {
        val a = operando1.toDoubleOrNull() ?: return display
        val b = display.toDoubleOrNull()   ?: return display
        val resultado = when (operador) {
            "÷" -> if (b != 0.0) a / b else Double.NaN
            "×" -> a * b
            "−" -> a - b
            "+" -> a + b
            else -> b
        }
        return if (resultado % 1.0 == 0.0) resultado.toLong().toString()
        else resultado.toString()
    }

    fun onBoton(boton: Botones) {
        when (boton.tipo) {
            TipoBoton.ESPECIAL -> when (boton.rotulo) {
                "AC" -> { display = "0"; operando1 = ""; operador = ""; nuevaEntrada = true }
                "⌫"  -> { display = if (display.length > 1) display.dropLast(1) else "0" }
                "%"  -> { display = (display.toDoubleOrNull()?.div(100) ?: 0.0).toString() }
            }
            TipoBoton.OPERADOR -> { operando1 = display; operador = boton.rotulo; nuevaEntrada = true }
            TipoBoton.IGUAL    -> { display = calcular(); operando1 = ""; operador = ""; nuevaEntrada = true }
            TipoBoton.NUMERO   -> {
                display = when {
                    nuevaEntrada                                  -> { nuevaEntrada = false; boton.rotulo }
                    display == "0" && boton.rotulo != "."        -> boton.rotulo
                    boton.rotulo == "." && display.contains(".") -> display
                    else                                          -> display + boton.rotulo
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorFondo)
            .statusBarsPadding()
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Barra superior con ← ArrowBack
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint               = Color(0xFF1A1A1A),
                    modifier           = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text       = "Calculadora",
                fontSize   = 20.sp,
                fontWeight = FontWeight.Medium,
                color      = Color(0xFF1A1A1A)
            )
        }

        // Display
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Column(horizontalAlignment = Alignment.End) {
                if (operando1.isNotEmpty()) {
                    Text(text = "$operando1 $operador", fontSize = 22.sp, color = Color(0xFF888888))
                }
                Text(
                    text       = display,
                    fontSize   = 56.sp,
                    fontWeight = FontWeight.Light,
                    color      = Color(0xFF1A1A1A),
                    textAlign  = TextAlign.End
                )
            }
        }

        // Teclado
        LazyColumn(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            contentPadding        = PaddingValues(bottom = 16.dp),
            verticalArrangement   = Arrangement.spacedBy(12.dp),
            userScrollEnabled     = false
        ) {
            items(filasCalculadora.size) { index ->
                LazyRow(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    userScrollEnabled     = false
                ) {
                    items(filasCalculadora[index].size) { colIndex ->
                        val boton      = filasCalculadora[index][colIndex]
                        val colorFondo = when (boton.tipo) {
                            TipoBoton.IGUAL    -> ColorBtnIgual
                            TipoBoton.ESPECIAL -> ColorBtnEspecial
                            TipoBoton.OPERADOR -> ColorBtnEspecial
                            else               -> ColorBtnNormal
                        }
                        val colorTexto = if (boton.tipo == TipoBoton.IGUAL) Color.White
                        else Color(0xFF1A1A1A)

                        Button(
                            onClick        = { onBoton(boton) },
                            modifier       = Modifier.size(78.dp),
                            shape          = CircleShape,
                            colors         = ButtonDefaults.buttonColors(containerColor = colorFondo),
                            elevation      = ButtonDefaults.buttonElevation(
                                defaultElevation = 4.dp,
                                pressedElevation = 1.dp
                            ),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text      = boton.rotulo,
                                fontSize  = when (boton.rotulo) {
                                    "AC"            -> 20.sp
                                    "÷","×","−","+" -> 26.sp
                                    "="             -> 28.sp
                                    else            -> 24.sp
                                },
                                color     = colorTexto,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// CÁMARA INTERNA
// Viewfinder simulado | PhotoCamera = disparar | SwitchCamera = rotar
// ArrowBack ← para volver
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PantallaCamara(navController: NavController) {

    val context = LocalContext.current

    var camaraFrontal by remember { mutableStateOf(false) }
    var modoFlash     by remember { mutableStateOf(false) }
    var fotoTomada    by remember { mutableStateOf(false) }
    var contadorFotos by remember { mutableStateOf(0) }

    LaunchedEffect(fotoTomada) {
        if (fotoTomada) { delay(200L); fotoTomada = false }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        // Viewfinder — 78% superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.78f)
                .align(Alignment.TopCenter)
        ) {
            Image(
                painter = painterResource(
                    id = if (camaraFrontal) R.drawable.imgsnpy else R.drawable.montana
                ),
                contentDescription = "Viewfinder",
                modifier           = Modifier.fillMaxSize(),
                contentScale       = ContentScale.Crop
            )

            // Flash visual
            if (fotoTomada) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White.copy(alpha = 0.65f))
                )
            }

            // Cuadro de enfoque
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.Center)
            ) {
                val grosor = 2.dp
                val lado   = 20.dp
                val blanco = Color.White.copy(alpha = 0.90f)
                Box(Modifier.size(lado, grosor).background(blanco).align(Alignment.TopStart))
                Box(Modifier.size(grosor, lado).background(blanco).align(Alignment.TopStart))
                Box(Modifier.size(lado, grosor).background(blanco).align(Alignment.TopEnd))
                Box(Modifier.size(grosor, lado).background(blanco).align(Alignment.TopEnd))
                Box(Modifier.size(lado, grosor).background(blanco).align(Alignment.BottomStart))
                Box(Modifier.size(grosor, lado).background(blanco).align(Alignment.BottomStart))
                Box(Modifier.size(lado, grosor).background(blanco).align(Alignment.BottomEnd))
                Box(Modifier.size(grosor, lado).background(blanco).align(Alignment.BottomEnd))
            }

            // Etiqueta cámara activa
            Text(
                text     = if (camaraFrontal) "Frontal" else "Trasera",
                fontSize = 12.sp,
                color    = Color.White.copy(alpha = 0.75f),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(top = 8.dp)
                    .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            )

            // Contador de fotos
            if (contadorFotos > 0) {
                Text(
                    text     = "📷 $contadorFotos",
                    fontSize = 12.sp,
                    color    = Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(top = 8.dp, end = 12.dp)
                        .background(Color.Black.copy(alpha = 0.40f), RoundedCornerShape(20.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        // Panel inferior de controles
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(Color(0xFF0F0F0F))
                .navigationBarsPadding()
                .padding(vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier              = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 36.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                // ← ArrowBack
                IconButton(
                    onClick  = { navController.popBackStack() },
                    modifier = Modifier
                        .size(54.dp)
                        .background(Color.White.copy(alpha = 0.10f), CircleShape)
                ) {
                    Icon(
                        imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint               = Color.White,
                        modifier           = Modifier.size(26.dp)
                    )
                }

                // PhotoCamera — disparador
                IconButton(
                    onClick  = {
                        fotoTomada = true
                        contadorFotos++
                        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .size(76.dp)
                        .background(Color.White, CircleShape)
                ) {
                    Icon(
                        imageVector        = Icons.Default.PhotoCamera,
                        contentDescription = "Tomar foto",
                        tint               = Color.Black,
                        modifier           = Modifier.size(38.dp)
                    )
                }

                // SwitchCamera — cambiar lente
                IconButton(
                    onClick  = { camaraFrontal = !camaraFrontal },
                    modifier = Modifier
                        .size(54.dp)
                        .background(Color.White.copy(alpha = 0.10f), CircleShape)
                ) {
                    Icon(
                        imageVector        = Icons.Default.SwitchCamera,
                        contentDescription = "Cambiar cámara",
                        tint               = Color.White,
                        modifier           = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = { modoFlash = !modoFlash }) {
                Icon(
                    imageVector        = Icons.Default.FlashlightOn,
                    contentDescription = "Flash",
                    tint               = if (modoFlash) Color.Yellow else Color.White.copy(alpha = 0.45f),
                    modifier           = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text     = if (modoFlash) "Flash ON" else "Flash OFF",
                    color    = if (modoFlash) Color.Yellow else Color.White.copy(alpha = 0.45f),
                    fontSize = 13.sp
                )
            }
        }
    }
}

// Nueva pantalla de llamada simulada
@Composable
fun PantallaLlamada(navController: NavController) {

    var estado        by remember { mutableStateOf("Marcando…") }
    var segundos      by remember { mutableStateOf(0) }
    var llamandoActivo by remember { mutableStateOf(false) }
    var marcado       by remember { mutableStateOf("") }
    var silenciado    by remember { mutableStateOf(false) }
    var altavoz       by remember { mutableStateOf(false) }

    // Simulación: después de 2 s pasa a "En llamada"
    LaunchedEffect(Unit) {
        delay(2000L)
        estado = "En llamada"
        llamandoActivo = true
    }

    // Cronómetro
    LaunchedEffect(llamandoActivo) {
        if (llamandoActivo) {
            while (true) {
                delay(1000L)
                segundos++
            }
        }
    }

    val duracion = String.format(
        Locale.getDefault(),
        "%02d:%02d",
        segundos / 60,
        segundos % 60
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // ── Bloque superior ──────────────────────────────────────
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 40.dp)
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .background(Color(0xFF2C2C2E), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector        = Icons.Default.Phone,
                        contentDescription = null,
                        tint               = Color.White.copy(alpha = 0.55f),
                        modifier           = Modifier.size(52.dp)
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                // Número marcado o nombre
                Text(
                    text       = if (marcado.isEmpty()) "Número desconocido" else marcado,
                    fontSize   = 28.sp,
                    color      = Color.White,
                    fontWeight = FontWeight.Light,
                    textAlign  = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text     = if (llamandoActivo) duracion else estado,
                    fontSize = 16.sp,
                    color    = Color.White.copy(alpha = 0.55f)
                )
            }

            // ── Teclado de marcado numérico ───────────────────────────
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 8.dp)
            ) {

                // Display del número escrito
                if (marcado.isNotEmpty()) {
                    Text(
                        text      = marcado,
                        fontSize  = 26.sp,
                        color     = Color.White,
                        textAlign = TextAlign.Center,
                        modifier  = Modifier.padding(bottom = 12.dp)
                    )
                }

                // Teclado 3×4
                val teclas = listOf(
                    listOf("1","2","3"),
                    listOf("4","5","6"),
                    listOf("7","8","9"),
                    listOf("*","0","#")
                )

                teclas.forEach { fila ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        modifier = Modifier.padding(vertical = 6.dp)
                    ) {
                        fila.forEach { digito ->
                            OutlinedButton(
                                onClick  = { marcado += digito },
                                modifier = Modifier.size(72.dp),
                                shape    = CircleShape,
                                border   = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                                colors   = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.White.copy(alpha = 0.08f)
                                ),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text(
                                    text      = digito,
                                    fontSize  = 22.sp,
                                    color     = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Fila botones: silencio | COLGAR | altavoz
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    // Silencio
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick  = { silenciado = !silenciado },
                            modifier = Modifier
                                .size(60.dp)
                                .background(
                                    color  = if (silenciado) Color.White.copy(alpha = 0.25f)
                                    else Color.White.copy(alpha = 0.10f),
                                    shape  = CircleShape
                                )
                        ) {
                            Icon(
                                imageVector        = if (silenciado)
                                    Icons.Default.MicOff
                                else Icons.Default.Mic,
                                contentDescription = "Silencio",
                                tint               = Color.White,
                                modifier           = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Silencio", fontSize = 11.sp, color = Color.White.copy(alpha = 0.55f))
                    }

                    // COLGAR
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick  = { navController.popBackStack() },
                            modifier = Modifier
                                .size(72.dp)
                                .background(Color(0xFFE53935), CircleShape)
                        ) {
                            Icon(
                                imageVector        = Icons.Default.CallEnd,
                                contentDescription = "Colgar",
                                tint               = Color.White,
                                modifier           = Modifier.size(34.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Colgar", fontSize = 11.sp, color = Color.White.copy(alpha = 0.55f))
                    }

                    // Altavoz
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        IconButton(
                            onClick  = { altavoz = !altavoz },
                            modifier = Modifier
                                .size(60.dp)
                                .background(
                                    color  = if (altavoz) Color.White.copy(alpha = 0.25f)
                                    else Color.White.copy(alpha = 0.10f),
                                    shape  = CircleShape
                                )
                        ) {
                            Icon(
                                imageVector        = Icons.Default.VolumeUp,
                                contentDescription = "Altavoz",
                                tint               = Color.White,
                                modifier           = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Altavoz", fontSize = 11.sp, color = Color.White.copy(alpha = 0.55f))
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// NAVEGACIÓN
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun Navegacion() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Bloqueo") {
        composable("Bloqueo")     { PantallaBloqueo(navController) }
        composable("Principal")   { PantallaPrincipal(navController) }
        composable("Calculadora") { PantallaCalculadora(navController) }
        composable("Camara")      { PantallaCamara(navController) }
        composable("Llamada")     { PantallaLlamada(navController) }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Navegacion()
}