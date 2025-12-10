package com.example.huertohogar.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.huertohogar.data.remote.dto.ProductDto

@Composable
fun ProductList(
    productos: List<ProductDto>,
    onAdd: (ProductDto) -> Unit,
    onVerDetalle: (ProductDto) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        contentPadding = PaddingValues(8.dp)
    ) {
        items(productos) { producto ->

            ProductCard(
                product = producto,
                onClick = { onVerDetalle(producto) },
                onAdd = { onAdd(producto) }
            )
        }
    }
}
