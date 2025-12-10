package com.example.huertohogar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.huertohogar.ui.components.BarraNavegacion
import com.example.huertohogar.ui.navigation.AppNavGraph
import com.example.huertohogar.ui.theme.HuertoHogarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            HuertoHogarTheme {
                val nav = rememberNavController()
                val entradaPilaNav by nav.currentBackStackEntryAsState()
                val rutaActual = entradaPilaNav?.destination?.route

                // Definir pantallas donde se muestra la barra
                val mostrarBarra = rutaActual in listOf(
                    "home", 
                    "catalogo", 
                    "carrito", 
                    "perfil", 
                    "misPedidos"
                )

                Scaffold(
                    bottomBar = {
                        if (mostrarBarra) {
                            BarraNavegacion(nav)
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        color = MaterialTheme.colorScheme.background,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        AppNavGraph(nav)
                    }
                }
            }
        }
    }
}
