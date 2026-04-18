package com.example.muebleskolossos

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ProductoMueble(
    val nombre: String,
    val precio: String,
    val imagenRes: Int
)

@Composable
fun ProductosScreen() {
    val listaProductos = listOf(
        ProductoMueble("Sofá Minimalista", "$6,899.00", R.drawable.sofa),
        ProductoMueble("Sillón de Lectura", "$14,999.00", R.drawable.sillon),
        ProductoMueble("Mesa Spezza Nogal", "$11,249.10", R.drawable.mesa),
        ProductoMueble("Tocador Moderno", "$8,500.00", R.drawable.tocador),
        ProductoMueble("Recámara Giannis", "$13,999.00", R.drawable.banner_recamara),
        ProductoMueble("Mesa Dixon Nogal", "$10,599.00", R.drawable.mesa),
        ProductoMueble("Sofá 3 Plazas Málaga", "$14,999.00", R.drawable.sofa),
        ProductoMueble("Sillón Clásico", "$5,450.00", R.drawable.sillon)
    )

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F8F8))) {
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text(stringResource(R.string.search_hint)) },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(listaProductos) { producto ->
                ItemProducto(producto)
            }
        }
    }
}

@Composable
fun ItemProducto(producto: ProductoMueble) {
    Card(
        modifier = Modifier.fillMaxWidth().height(260.dp),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(160.dp).background(Color(0xFFF1F1F1))) {
                Image(
                    painter = painterResource(id = producto.imagenRes),
                    contentDescription = producto.nombre,
                    modifier = Modifier.fillMaxSize().padding(12.dp),
                    contentScale = ContentScale.Fit
                )
            }

            Column(modifier = Modifier.padding(12.dp).fillMaxWidth()) {
                Text(text = producto.nombre, fontSize = 14.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, color = Color.Black)
                Text(text = producto.precio, fontSize = 16.sp, color = Color(0xFF8E67AB), fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(vertical = 4.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    IconButton(onClick = { }, modifier = Modifier.size(32.dp).background(Color(0xFF221F1F), CircleShape)) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}