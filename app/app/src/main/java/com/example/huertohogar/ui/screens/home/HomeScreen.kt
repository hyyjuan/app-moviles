package com.example.huertohogar.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.huertohogar.R
import com.example.huertohogar.ui.components.HuertoButton
import com.example.huertohogar.ui.components.HuertoCard

@Composable
fun HomeScreen(nav: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Imagen hero — la reemplazas por tu imagen real
        Image(
            painter = painterResource(R.drawable.tomates),
            contentDescription = "Huerto Hogar",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .padding(bottom = 16.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Bienvenido a HuertoHogar",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Productos frescos, saludables y naturales directo a tu hogar.",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        HuertoButton(
            text = "Explorar catálogo",
            onClick = { nav.navigate("catalogo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "¿Por qué elegirnos?",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        HuertoCard(modifier = Modifier.fillMaxWidth()) {
            Text("🌱 Productos 100% frescos y naturales")
        }

        Spacer(modifier = Modifier.height(12.dp))

        HuertoCard(modifier = Modifier.fillMaxWidth()) {
            Text("🚚 Despacho rápido dentro de Valparaíso")
        }

        Spacer(modifier = Modifier.height(12.dp))

        HuertoCard(modifier = Modifier.fillMaxWidth()) {
            Text("💚 Calidad garantizada a precios justos")
        }


    }
}
