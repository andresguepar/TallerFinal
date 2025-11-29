package com.example.tallerfinal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tallerfinal.model.Item
import com.example.tallerfinal.viewmodel.ItemViewModel

@Composable
fun ItemListScreen(modifier: Modifier = Modifier, viewModel: com.example.tallerfinal.viewmodel.ItemsViewModel) {
    val items by viewModel.items.collectAsStateWithLifecycle(initialValue = emptyList())
    var text by rememberSaveable { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Nuevo item") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("input-field")
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            viewModel.addItem(text)
            text = ""
        }) {
            Text("Agregar")
        }
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.testTag("lista")) {
            items(items, key = { it.id }) { item ->
                ItemRow(item = item, onDelete = { viewModel.deleteItem(item) })
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun ItemRow(item: Item, onDelete: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = item.title, style = MaterialTheme.typography.bodyLarge)
        OutlinedButton(onClick = onDelete) { Text("Eliminar") }
    }
}
