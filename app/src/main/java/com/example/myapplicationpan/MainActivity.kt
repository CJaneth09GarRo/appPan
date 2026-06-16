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
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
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
// DOCK INFERIOR — 4 iconos estilo iOS (Mensajes, CameraFront, Camara, Teléfono)
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun DockInferior() {
    val context = LocalContext.current

    val iconosDock = listOf(
        Triple(Icons.Default.Chat,        "Mensajes", "sms:"),
        Triple(Icons.Default.CameraFront, "Selfie",   MediaStore.ACTION_IMAGE_CAPTURE),
        Triple(Icons.Default.Camera,      "Cámara",   MediaStore.ACTION_IMAGE_CAPTURE),
        Triple(Icons.Default.Phone,       "Teléfono", "tel:")
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFD1D1D6))
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        iconosDock.forEach { (icono, label, accion) ->
            IconButton(
                onClick = {
                    try {
                        when {
                            accion == MediaStore.ACTION_IMAGE_CAPTURE -> {
                                context.startActivity(Intent(accion))
                            }
                            accion.startsWith("sms:") -> {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(accion)))
                            }
                            accion.startsWith("tel:") -> {
                                context.startActivity(Intent(Intent.ACTION_DIAL))
                            }
                            else -> {}
                        }
                    } catch (_: Exception) {}
                },
                modifier = Modifier
                    .size(62.dp)
                    .background(Color(0xFFE5E5EA), RoundedCornerShape(16.dp))
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = label,
                    tint = Color(0xFF1C1C1E),
                    modifier = Modifier.size(30.dp)
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// BOTÓN BUSCAR — pill centrado sobre el dock
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun BotonBuscar() {
    val context = LocalContext.current

    Button(
        onClick = {
            try {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
            } catch (_: Exception) {}
        },
        modifier = Modifier
            .height(44.dp)
            .width(180.dp),
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFE5E5EA).copy(alpha = 0.92f)
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        contentPadding = PaddingValues(horizontal = 20.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Buscar",
            tint = Color(0xFF3A3A3C),
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Buscar",
            color = Color(0xFF3A3A3C),
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PAGER PRINCIPAL — 3 páginas deslizables
//   0 → PaginaDuolingo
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

    Column(modifier = Modifier.fillMaxSize()) {

        Box(modifier = Modifier.weight(1f)) {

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

            // Puntitos indicadores + botón Buscar, centrados sobre el dock
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                BotonBuscar()

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(3) { index ->
                        val activo = pagerState.currentPage == index
                        Box(
                            modifier = Modifier
                                .size(if (activo) 9.dp else 6.dp)
                                .background(
                                    color = if (activo) Color(0xFF3A3A3C)
                                    else Color(0xFF3A3A3C).copy(alpha = 0.35f),
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        }

        // Dock inferior fijo
        DockInferior()
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 0 — Duolingo
// Fondo: imgsnpy claro | fecha, hora, buscador Google, widget Duolingo
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PaginaDuolingo() {

    var horaActual  by remember { mutableStateOf("") }
    var fechaActual by remember { mutableStateOf("") }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        while (true) {
            val ahora = Calendar.getInstance()
            horaActual = String.format(
                Locale.getDefault(), "%02d:%02d",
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
            painter            = painterResource(id = R.drawable.imgsnpy),
            contentDescription = "Fondo Snoopy",
            modifier           = Modifier.fillMaxSize(),
            contentScale       = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(top = 8.dp, bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Fecha + Hora estilizada
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text       = fechaActual,
                    fontSize   = 15.sp,
                    color      = Color(0xFF3A3A3C),
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp,
                    textAlign  = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(2.dp))
                // Horas y minutos separados con dos puntos pulsantes
                val partes = horaActual.split(":")
                val horas   = partes.getOrElse(0) { "00" }
                val minutos = partes.getOrElse(1) { "00" }
                var colonVisible by remember { mutableStateOf(true) }
                LaunchedEffect(Unit) {
                    while (true) { delay(500L); colonVisible = !colonVisible }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text          = horas,
                        fontSize      = 96.sp,
                        color         = Color(0xFF1C1C1E),
                        fontWeight    = FontWeight.ExtraLight,
                        letterSpacing = (-2).sp
                    )
                    Text(
                        text      = ":",
                        fontSize  = 80.sp,
                        color     = if (colonVisible) Color(0xFF1C1C1E) else Color(0xFF1C1C1E).copy(alpha = 0.15f),
                        fontWeight = FontWeight.Thin,
                        modifier  = Modifier.padding(horizontal = 4.dp)
                    )
                    Text(
                        text          = minutos,
                        fontSize      = 96.sp,
                        color         = Color(0xFF1C1C1E),
                        fontWeight    = FontWeight.ExtraLight,
                        letterSpacing = (-2).sp
                    )
                }
            }

            // Buscador Google estilo widget
            Button(
                onClick = {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
                    } catch (_: Exception) {}
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.88f)
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                // Logo G de Google
                Text("G", color = Color(0xFF4285F4), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("o", color = Color(0xFFEA4335), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("o", color = Color(0xFFFBBC05), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("g", color = Color(0xFF4285F4), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("l", color = Color(0xFF34A853), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("e", color = Color(0xFFEA4335), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.weight(1f))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Mic,    "Voz",   tint = Color(0xFF5F6368), modifier = Modifier.size(20.dp))
                    Icon(Icons.Default.Search, "Buscar",tint = Color(0xFF5F6368), modifier = Modifier.size(20.dp))
                }
            }

            // Widget Duolingo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF6A0DAD), RoundedCornerShape(24.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔥", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text       = "281 días",
                        fontSize   = 26.sp,
                        color      = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text  = "¡Duo te espera!",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                Image(
                    painter            = painterResource(id = R.drawable.duolingo),
                    contentDescription = "Racha Duolingo",
                    modifier           = Modifier
                        .fillMaxWidth(0.80f)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale       = ContentScale.Fit
                )
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 1 — Accesos Directos
// Fondo: imgsnpy claro | Botones estilo iOS (gris claro, redondeados)
// Llamada y Cámara redirigen con Intent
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp)
                .padding(top = 140.dp, bottom = 110.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            LazyVerticalGrid(
                columns               = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement   = Arrangement.spacedBy(14.dp),
                modifier              = Modifier.fillMaxWidth(),
                userScrollEnabled     = false
            ) {
                // Calculadora
                item {
                    BotonAccesoIOS(
                        label   = "Calculadora",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.Calculate,
                                contentDescription = "Calculadora",
                                tint               = Color(0xFF1C1C1E),
                                modifier           = Modifier.size(34.dp)
                            )
                        },
                        onClick = { navController.navigate("Calculadora") }
                    )
                }
                // Llamada → Intent directo al marcador
                item {
                    BotonAccesoIOS(
                        label   = "Teléfono",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.Phone,
                                contentDescription = "Teléfono",
                                tint               = Color(0xFF34C759),
                                modifier           = Modifier.size(34.dp)
                            )
                        },
                        onClick = {
                            try {
                                context.startActivity(Intent(Intent.ACTION_DIAL))
                            } catch (_: Exception) {}
                        }
                    )
                }
                // Cámara → Intent directo a la cámara del sistema
                item {
                    BotonAccesoIOS(
                        label   = "Cámara",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.Camera,
                                contentDescription = "Cámara",
                                tint               = Color(0xFF1C1C1E),
                                modifier           = Modifier.size(34.dp)
                            )
                        },
                        onClick = {
                            try {
                                context.startActivity(Intent(MediaStore.ACTION_IMAGE_CAPTURE))
                            } catch (_: Exception) {}
                        }
                    )
                }
                // YouTube
                item {
                    BotonAccesoIOS(
                        label   = "YouTube",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.PlayArrow,
                                contentDescription = "YouTube",
                                tint               = Color(0xFFFF0000),
                                modifier           = Modifier.size(38.dp)
                            )
                        },
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("vnd.youtube://"))
                                .apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
                            try { context.startActivity(intent) }
                            catch (_: Exception) {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com")))
                            }
                        }
                    )
                }
                // Play Store
                item {
                    BotonAccesoIOS(
                        label   = "Play Store",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.Shop,
                                contentDescription = "Play Store",
                                tint               = Color(0xFF00C853),
                                modifier           = Modifier.size(34.dp)
                            )
                        },
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("market://search?q=apps"))
                            try { context.startActivity(intent) }
                            catch (_: Exception) {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store")))
                            }
                        }
                    )
                }
                // Classroom
                item {
                    BotonAccesoIOS(
                        label   = "Classroom",
                        icono   = {
                            Icon(
                                imageVector        = Icons.Default.School,
                                contentDescription = "Classroom",
                                tint               = Color(0xFF1A73E8),
                                modifier           = Modifier.size(34.dp)
                            )
                        },
                        onClick = {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://classroom.google.com")))
                        }
                    )
                }
            }
        }
    }
}

// ── Botón cuadrado estilo iOS ─────────────────────────────────────────────────
@Composable
fun BotonAccesoIOS(
    label  : String,
    icono  : @Composable () -> Unit,
    onClick: () -> Unit
) {
    Button(
        onClick  = onClick,
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFE5E5EA)
        ),
        shape  = RoundedCornerShape(22.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier            = Modifier.fillMaxSize()
        ) {
            icono()
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text       = label,
                color      = Color(0xFF1C1C1E),
                fontSize   = 12.sp,
                fontWeight = FontWeight.Medium,
                textAlign  = TextAlign.Center,
                maxLines   = 1
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// PÁGINA 2 — Roku (control remoto real sobre fondo Snoopy)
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

        // Panel del control remoto centrado
        Column(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .align(Alignment.Center)
                .background(Color(0xFF1A1A2E).copy(alpha = 0.93f), RoundedCornerShape(24.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text       = "Dispositivo Roku (SIN CONEXIÓN)",
                color      = Color.White,
                fontSize   = 14.sp,
                fontWeight = FontWeight.Medium,
                textAlign  = TextAlign.Center
            )

            // Fila 1: Atrás, *, Replay, Home
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BtnRoku(icono = Icons.AutoMirrored.Filled.ArrowBack,  label = "Atrás")
                BtnRoku(icono = Icons.Default.Star,                   label = "Star")
                BtnRoku(icono = Icons.Default.Replay,                 label = "Replay")
                BtnRoku(icono = Icons.Default.Home,                   label = "Home")
            }

            // D-Pad
            Box(
                modifier = Modifier.size(180.dp),
                contentAlignment = Alignment.Center
            ) {
                // Fondo del D-Pad
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .background(Color(0xFF2D2D5E), CircleShape)
                )

                // Botón arriba
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(52.dp)
                        .align(Alignment.TopCenter)
                ) {
                    Icon(Icons.Default.KeyboardArrowUp, "Arriba", tint = Color.White, modifier = Modifier.size(28.dp))
                }
                // Botón izquierda
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(52.dp)
                        .align(Alignment.CenterStart)
                ) {
                    Icon(Icons.Default.KeyboardArrowLeft, "Izquierda", tint = Color.White, modifier = Modifier.size(28.dp))
                }
                // Botón OK central
                Button(
                    onClick = {},
                    modifier = Modifier
                        .size(60.dp)
                        .align(Alignment.Center),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3D3D7A)),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("OK", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                // Botón derecha
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(52.dp)
                        .align(Alignment.CenterEnd)
                ) {
                    Icon(Icons.Default.KeyboardArrowRight, "Derecha", tint = Color.White, modifier = Modifier.size(28.dp))
                }
                // Botón abajo
                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(52.dp)
                        .align(Alignment.BottomCenter)
                ) {
                    Icon(Icons.Default.KeyboardArrowDown, "Abajo", tint = Color.White, modifier = Modifier.size(28.dp))
                }
            }

            // Fila 2: Rebobinar, Play/Pausa, Avanzar
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BtnRokuWide(icono = Icons.Default.FastRewind,  label = "Rebobinar")
                BtnRokuWide(icono = Icons.Default.PlayArrow,   label = "Play/Pausa")
                BtnRokuWide(icono = Icons.Default.FastForward, label = "Avanzar")
            }
        }
    }
}

// ── Botón cuadrado del Roku ───────────────────────────────────────────────────
@Composable
fun BtnRoku(icono: ImageVector, label: String, size: Dp = 62.dp) {
    IconButton(
        onClick  = {},
        modifier = Modifier
            .size(size)
            .background(Color(0xFF2A2A4A), RoundedCornerShape(12.dp))
    ) {
        Icon(icono, label, tint = Color.White, modifier = Modifier.size(24.dp))
    }
}

// ── Botón ancho del Roku (transporte) ────────────────────────────────────────
@Composable
fun BtnRokuWide(icono: ImageVector, label: String) {
    IconButton(
        onClick  = {},
        modifier = Modifier
            .size(width = 84.dp, height = 56.dp)
            .background(Color(0xFF2A2A4A), RoundedCornerShape(12.dp))
    ) {
        Icon(icono, label, tint = Color.White, modifier = Modifier.size(26.dp))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// CALCULADORA FUNCIONAL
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
// NAVEGACIÓN — sin rutas de Cámara ni Llamada internas
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun Navegacion() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Bloqueo") {
        composable("Bloqueo")     { PantallaBloqueo(navController) }
        composable("Principal")   { PantallaPrincipal(navController) }
        composable("Calculadora") { PantallaCalculadora(navController) }
    }
}