package com.example.huertohogar.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstadoPedidoSelector(
    estadoActual: String,
    onChange: (String) -> Unit
) {
    val estados = listOf(
        "PENDIENTE",
        "EN PREPARACIÓN",
        "EN CAMINO",
        "ENTREGADO"
    )

    var expanded by remember { mutableStateOf(false) }
    var seleccionado by remember { mutableStateOf(estadoActual) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {

        OutlinedTextField(
            value = seleccionado,
            onValueChange = {},
            readOnly = true,
            label = { Text("Cambiar estado") },
            modifier = Modifier.menuAnchor()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            estados.forEach { estado ->
                DropdownMenuItem(
                    text = { Text(estado) },
                    onClick = {
                        seleccionado = estado
                        expanded = false
                        onChange(estado)
                    }
                )
            }
        }
    }
}
