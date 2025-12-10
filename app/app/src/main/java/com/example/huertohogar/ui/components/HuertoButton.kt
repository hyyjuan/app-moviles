package com.example.huertohogar.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.huertohogar.ui.theme.GreenPrimary
import com.example.huertohogar.ui.theme.GreenDark

@Composable
fun HuertoButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = GreenPrimary,
            contentColor = androidx.compose.ui.graphics.Color.White
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(vertical = 4.dp),
            style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
        )
    }
}
