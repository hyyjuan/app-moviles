package com.example.huertohogar.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

@Composable
fun CustomModal(
    title: String,
    content: @Composable () -> Unit,
    onClose: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        text = { content() },
        confirmButton = {
            TextButton(onClick = onClose) { Text("Cerrar") }
        },
        tonalElevation = 6.dp
    )
}
