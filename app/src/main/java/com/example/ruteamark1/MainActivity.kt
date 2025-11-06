package com.example.ruteamark1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ruteamark1.ui.theme.RuteaMark1Theme
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(this, getSharedPreferences("osmdroid", MODE_PRIVATE))

        setContent {
            RuteaMark1Theme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") { LoginScreen(navController) }
                    composable("menu") { MenuScreen(navController) }
                    composable("rutas") { RutasScreen(navController) }
                    composable("taxis") { TaxisScreen(navController) }
                    composable("anuncios") { AnunciosScreen(navController) }
                    composable("quejas") { QuejasScreen(navController) }

                    // Mapas para cada ruta
                    for (i in 1..10) {
                        composable("mapaRuta$i") { MapaRutaScreen(ruta = i, navController = navController) }
                    }
                }
            }
        }
    }
}

// ------------------------- LOGIN -------------------------
@Composable
fun LoginScreen(navController: NavHostController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Rutea",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = { navController.navigate("menu") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.width(200.dp).height(50.dp)
            ) {
                Text("Entrar", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}

// ------------------------- MENÚ -------------------------
@Composable
fun MenuScreen(navController: NavHostController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Menú Principal",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(25.dp))

            MenuButton("Rutas", Icons.Filled.DirectionsBus) { navController.navigate("rutas") }
            MenuButton("Taxis", Icons.Filled.LocalTaxi) { navController.navigate("taxis") }
            MenuButton("Anuncios", Icons.Filled.Announcement) { navController.navigate("anuncios") }
            MenuButton("Quejas", Icons.Filled.Report) { navController.navigate("quejas") }
        }
    }
}

// Botón reutilizable del menú (negro)
@Composable
fun MenuButton(text: String, icon: ImageVector, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .padding(vertical = 8.dp)
            .width(220.dp)
            .height(55.dp)
    ) {
        Icon(icon, contentDescription = text, tint = Color.White)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 18.sp, color = Color.White)
    }
}

// ------------------------- RUTAS -------------------------
@Composable
fun RutasScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Rutas disponibles",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(25.dp))

        for (i in 1..10) {
            Button(
                onClick = { navController.navigate("mapaRuta$i") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .width(220.dp)
                    .height(55.dp)
                    .padding(vertical = 6.dp)
            ) {
                Text("Ver ruta $i", color = Color.White, fontSize = 18.sp)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.width(220.dp).height(50.dp)
        ) {
            Text("Volver al menú", color = Color.White)
        }
    }
}

// ------------------------- MAPA CON PARADAS -------------------------
@Composable
fun MapaRutaScreen(ruta: Int, navController: NavHostController) {
    val coordenadas = when (ruta) {
        1 -> GeoPoint(19.4326, -99.1332)
        2 -> GeoPoint(20.6736, -103.3440)
        3 -> GeoPoint(21.1619, -86.8515)
        4 -> GeoPoint(19.7008, -101.1844)
        5 -> GeoPoint(32.5149, -117.0382)
        6 -> GeoPoint(25.6866, -100.3161)
        7 -> GeoPoint(17.0732, -96.7266)
        8 -> GeoPoint(22.1565, -100.9855)
        9 -> GeoPoint(18.4655, -97.3925)
        10 -> GeoPoint(16.8531, -99.8237)
        else -> GeoPoint(19.4326, -99.1332)
    }

    val paradas = when (ruta) {
        1 -> listOf("Parada A", "Parada B", "Parada C")
        2 -> listOf("Parada D", "Parada E", "Parada F")
        3 -> listOf("Parada G", "Parada H", "Parada I")
        else -> listOf("Parada X", "Parada Y", "Parada Z")
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Ruta $ruta",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp),
            color = Color.Black
        )

        AndroidView(
            factory = { context ->
                MapView(context).apply {
                    setMultiTouchControls(true)
                    controller.setZoom(14.0)
                    controller.setCenter(coordenadas)
                    tileProvider.tileSource = TileSourceFactory.MAPNIK

                    val marker = Marker(this)
                    marker.position = coordenadas
                    marker.title = "Centro Ruta $ruta"
                    overlays.add(marker)

                    paradas.forEachIndexed { index, parada ->
                        val offset = index * 0.0015
                        val markerParada = Marker(this)
                        markerParada.position = GeoPoint(coordenadas.latitude + offset, coordenadas.longitude + offset)
                        markerParada.title = parada
                        overlays.add(markerParada)
                    }
                }
            },
            modifier = Modifier.weight(1f).fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Paradas de la ruta:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 16.dp), color = Color.Black)
        for (parada in paradas) {
            Text("• $parada", modifier = Modifier.padding(start = 32.dp, top = 4.dp), color = Color.Black)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(50.dp)
        ) {
            Text("⬅ Volver a rutas", color = Color.White)
        }
    }
}

// ------------------------- PANTALLAS SECUNDARIAS -------------------------
@Composable fun TaxisScreen(navController: NavHostController) { ScreenTemplate("Taxis", navController) }
@Composable fun AnunciosScreen(navController: NavHostController) { ScreenTemplate("Anuncios", navController) }
@Composable fun QuejasScreen(navController: NavHostController) { ScreenTemplate("Quejas", navController) }

@Composable
fun ScreenTemplate(title: String, navController: NavHostController) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Volver", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}
