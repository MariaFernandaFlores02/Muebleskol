package com.example.muebleskolossos

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Pedido(

    val id: String,

    val producto: String,

    val estado: String,

    val ubicacion: String

)

// 1. Estructura de pedidos (Se mantiene igual)
@Composable
fun PerfilScreen(
    onBack: () -> Unit,
    onIrAPagos: () -> Unit,
    onIrADirecciones: () -> Unit,
    onLogout: () -> Unit // <--- Nuevo parámetro para cerrar sesión
) {
    val misPedidos = listOf(
        Pedido("001", "Sofá Kolossos", "En camino", "A 5km de tu casa"),
        Pedido("002", "Mesa de Centro", "En espera", "Almacén Central")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3EBF5))
            .verticalScroll(rememberScrollState())
    ) {
        // Cabecera Volver (Tu código original)
        Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.TopEnd) {
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Volver", color = Color.Black)
            }
        }

        // Datos de usuario (Tu código original)
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.AccountCircle, null, modifier = Modifier.size(100.dp).clip(CircleShape), tint = Color.Gray)
            Text("Nombre Completo", fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            Text("hey@gmail.com", color = Color.Gray)
        }

        Spacer(Modifier.height(30.dp))

        Column(modifier = Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            val cantidadPedidos = if (misPedidos.isNotEmpty()) misPedidos.size.toString() else null

            OpcionPerfil(
                icon = Icons.Default.ShoppingCart,
                title = "Mis pedidos",
                badge = cantidadPedidos,
                onClick = { /* Navegar a pedidos */ }
            )

            // Tarjeta de estatus de pedido (Tu código original)
            if (misPedidos.isNotEmpty()) {
                val ultimoPedido = misPedidos.first()
                Card(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x205C79B3)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, null, modifier = Modifier.size(16.dp), tint = Color(0xFF5C79B3))
                            Spacer(Modifier.width(8.dp))
                            Text("Estatus: ${ultimoPedido.estado}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text(
                            text = "${ultimoPedido.producto} está en: ${ultimoPedido.ubicacion}",
                            fontSize = 13.sp,
                            modifier = Modifier.padding(start = 24.dp)
                        )
                    }
                }
            }

            // Opciones de Perfil (Conectadas)
            OpcionPerfil(Icons.Default.Star, "Métodos de pago", onClick = onIrAPagos)
            OpcionPerfil(Icons.Default.Home, "Direcciones guardadas", onClick = onIrADirecciones)

            // CONEXIÓN DE CERRAR SESIÓN
            OpcionPerfil(
                icon = Icons.Default.Close,
                title = "Cerrar sesión",
                isExit = true,
                onClick = onLogout // <--- Ahora al darle clic, ejecuta onLogout
            )
        }
    }
}

// ... El resto del archivo (DireccionesScreen, CarritoPagosScreen, OpcionPerfil) se mantiene igual ...
@Composable
fun CarritoPagosScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD9D9D9))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = RoundedCornerShape(4.dp), color = Color.White) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ShoppingCart, null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Carrito", fontWeight = FontWeight.Bold)
                }
            }
            Button(
                onClick = onBack,
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Volver", color = Color.Black)
            }
        }

        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth().weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
                Text("Productos", fontSize = 18.sp)
                Spacer(Modifier.height(8.dp))
                Box(Modifier.fillMaxWidth().height(40.dp).border(1.dp, Color.LightGray, RoundedCornerShape(4.dp)))

                Spacer(Modifier.height(24.dp))
                Text("Resumen", fontSize = 18.sp, fontWeight = FontWeight.Bold)

                Row(Modifier.fillMaxWidth().padding(top = 8.dp), Arrangement.SpaceBetween) {
                    Text("Subtotal")
                    Text("$0")
                }
                Row(Modifier.fillMaxWidth().padding(top = 4.dp), Arrangement.SpaceBetween) {
                    Text("Envio")
                    Text("$0")
                }
                Divider(Modifier.padding(vertical = 8.dp))
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Total", fontWeight = FontWeight.Bold)
                    Text("$0", fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.height(24.dp))

                Text("Métodos de pago aceptados", fontSize = 12.sp, color = Color.Gray)
                Spacer(Modifier.height(40.dp))

                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F3F9)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Cambiar metodo de pago", color = Color.Black)
                }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F3F9)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Cambiar direccion", color = Color.Black)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        TextButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text("← Seguir comprando", color = Color(0xFF5C2D91))
        }
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C2D91)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Continuar a pago")
        }
    }
}

// --- NUEVA PANTALLA DE DIRECCIONES ---
@Composable
fun DireccionesScreen(onBack: () -> Unit) {
    var direccionActual by remember { mutableStateOf("Av. Tecnológico #123, Col. Centro, Monterrey") }
    var esModoEdicion by remember { mutableStateOf(false) }
    var borradorDireccion by remember { mutableStateOf(direccionActual) }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF3EBF5)).padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            Text("Mis Direcciones", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Dirección principal", color = Color.Gray, fontSize = 14.sp)

                if (esModoEdicion) {
                    OutlinedTextField(
                        value = borradorDireccion,
                        onValueChange = { borradorDireccion = it },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        label = { Text("Editar dirección") }
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { direccionActual = borradorDireccion; esModoEdicion = false }, modifier = Modifier.weight(1f)) { Text("Guardar") }
                        OutlinedButton(onClick = { esModoEdicion = false }, modifier = Modifier.weight(1f)) { Text("Cancelar") }
                    }
                } else {
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(direccionActual, modifier = Modifier.weight(1f), fontSize = 16.sp)
                        IconButton(onClick = { borradorDireccion = direccionActual; esModoEdicion = true }) {
                            Icon(Icons.Default.Edit, "Editar", tint = Color(0xFF5C79B3))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun OpcionPerfil(
    icon: ImageVector,
    title: String,
    badge: String? = null,
    isExit: Boolean = false,
    onClick: () -> Unit = {}
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = if (isExit) Color(0xFF5C79B3) else Color.Black)
            Text(text = title, modifier = Modifier.weight(1f).padding(start = 16.dp), fontWeight = FontWeight.Medium)

            if (badge != null) {
                Surface(color = Color(0xFFD35D47), shape = CircleShape, modifier = Modifier.size(22.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(badge, color = Color.White, fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.width(8.dp))
            }
            Icon(Icons.Default.ArrowForward, null, tint = Color.Gray)
        }
    }
}