package com.example.huertohogar.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup

@Composable
fun ToastMessage(
    message: String,
    visible: Boolean
) {
    if (visible) {
        Popup(alignment = Alignment.BottomCenter) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    text = message,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = androidx.compose.ui.Modifier.padding(12.dp)
                )
            }
        }
    }
}
