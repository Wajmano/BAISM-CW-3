package com.example.rickmorty.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(vm: MainViewModel = viewModel()) {
    val characters by vm.characters
    val selected by vm.selected
    val error by vm.error
    var idText by remember { mutableStateOf("1") }

    Scaffold(topBar = { TopAppBar(title = { Text("Rick & Morty") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { vm.loadAll() }) { Text("Lista postaci") }
                OutlinedTextField(
                    value = idText,
                    onValueChange = { input -> idText = input.filter { it.isDigit() } },
                    label = { Text("ID") },
                    singleLine = true,
                    modifier = Modifier.width(110.dp)
                )
                Button(onClick = { idText.toIntOrNull()?.let { vm.loadById(it) } }) {
                    Text("Postać po ID")
                }
            }

            error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            selected?.let { c ->
                Card {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(c.name, style = MaterialTheme.typography.titleMedium)
                        Text("ID: ${c.id}")
                        Text("Status: ${c.status}")
                        Text("Gatunek: ${c.species}")
                        Text("Płeć: ${c.gender}")
                    }
                }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                items(characters) { c ->
                    ListItem(
                        headlineContent = { Text(c.name) },
                        supportingContent = { Text("#${c.id} • ${c.status} • ${c.species}") }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
