package com.example.muebleskolossos

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
// ESTOS TRES SON LOS QUE SOLUCIONAN EL ERROR DE 'remember':
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
// --------------------------------------------------------
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigate: (String) -> Unit, onOpenMenu: () -> Unit, currentScreen: String) {
    var verPagosEnPerfil by remember { mutableStateOf(false) }
    var verDirecciones by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            if (currentScreen != "perfil") {
                TopAppBar(
                    title = {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                            Text("Para ti", fontSize = 14.sp, modifier = Modifier.padding(horizontal = 8.dp).clickable { onNavigate("home") })
                            Text("Productos", fontSize = 14.sp, modifier = Modifier.padding(horizontal = 8.dp).clickable { onNavigate("productos") })
                            Text("Conocer más", fontSize = 14.sp, modifier = Modifier.padding(horizontal = 8.dp).clickable { onNavigate("conocer_mas") })
                        }
                    },
                    navigationIcon = { IconButton(onClick = onOpenMenu) { Icon(Icons.Default.Menu, null) } },
                    actions = { IconButton(onClick = { onNavigate("perfil") }) { Icon(Icons.Default.AccountCircle, null) } }
                )
            }
        }
    ) { innerPadding ->
        val finalModifier = if (currentScreen == "perfil") Modifier.fillMaxSize() else Modifier.fillMaxSize().padding(innerPadding)

        Box(modifier = finalModifier) {
            when(currentScreen) {
                "home" -> Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)) { HomeContent() }
                "productos" -> ProductosScreen()
                "conocer_mas" -> ConocenosScreen(onBack = { onNavigate("home") })
                "perfil" -> {
                    if (verPagosEnPerfil) {
                        CarritoPagosScreen(onBack = { verPagosEnPerfil = false })
                    } else if (verDirecciones) {
                        DireccionesScreen(onBack = { verDirecciones = false })
                    } else {
                        PerfilScreen(
                            onBack = { onNavigate("home") },
                            onIrAPagos = { verPagosEnPerfil = true },
                            onIrADirecciones = { verDirecciones = true },
                            onLogout = {
                                // AQUÍ LA LÓGICA DE SALIR:
                                onNavigate("login") // O la pantalla que uses para entrar
                            }
                        )
                    }
                }
            }
        }
    }
}

// ... (HomeContent, MuebleBanner y ConocenosScreen se quedan igual que los tienes)
@Composable
fun HomeContent() {
    Text("Estilos", fontSize = 20.sp, fontWeight = FontWeight.Bold)
    LazyRow(Modifier.padding(vertical = 12.dp)) {
        val estilos = listOf(R.drawable.sofa, R.drawable.sillon, R.drawable.mesa, R.drawable.tocador)
        items(estilos) { img ->
            Card(Modifier.size(100.dp).padding(end = 12.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))) {
                Image(painterResource(id = img), null, Modifier.fillMaxSize().padding(10.dp), contentScale = ContentScale.Fit)
            }
        }
    }
    Text("Inspiración", fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
    MuebleBanner("Sala de Estar", R.drawable.banner_sala)
    MuebleBanner("Recámara Principal", R.drawable.banner_recamara)
    MuebleBanner("Cocina Integral", R.drawable.banner_cocina)
}

@Composable
fun MuebleBanner(titulo: String, imagenRes: Int) {
    Box(modifier = Modifier.fillMaxWidth().height(180.dp).padding(vertical = 8.dp).clip(RoundedCornerShape(16.dp))) {
        Image(painterResource(id = imagenRes), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.3f)), contentAlignment = Alignment.Center) {
            Text(titulo, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ConocenosScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Color(0xFFE0E0E0)).verticalScroll(rememberScrollState())) {
        Row(Modifier.fillMaxWidth().background(Color.White).padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Conócenos", fontSize = 24.sp, fontWeight = FontWeight.Light)
            Button(onClick = onBack, shape = RoundedCornerShape(8.dp)) { Text("Volver") }
        }
        Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painterResource(id = R.drawable.kolossos), null, Modifier.size(150.dp).clip(CircleShape))
            Spacer(Modifier.height(20.dp))
            Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Text(
                    "Mueblería Kolossos nació del amor por los espacios acogedores. Cada mueble está pensado para crear hogares cálidos y llenos de historia.",
                    Modifier.padding(20.dp), textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(15.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Card(Modifier.weight(1f).height(150.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Misión", fontWeight = FontWeight.Bold)
                        Text("Crear muebles de calidad con materiales responsables.", fontSize = 12.sp)
                    }
                }
                Card(Modifier.weight(1f).height(150.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Visión", fontWeight = FontWeight.Bold)
                        Text("Ser líderes en muebles sustentables en todo el país.", fontSize = 12.sp)
                    }
                }
            }
            Card(Modifier.fillMaxWidth().padding(top = 15.dp), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Contáctanos", fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                        Icon(Icons.Default.Call, null, Modifier.size(18.dp))
                        Text(" +52 8134114386", fontSize = 14.sp)
                    }
                }
            }
        }
    }
}